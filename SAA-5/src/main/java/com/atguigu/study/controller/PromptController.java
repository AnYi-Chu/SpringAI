package com.atguigu.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.ToolResponseMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
public class PromptController {
    @Resource(name = "deepseekChatModel")
    private ChatModel deepseekChatModel;
    @Resource(name = "deepseekChatClient")
    private ChatClient deepseekChatClient;

    @GetMapping("/prompt/chat")
    public Flux<String> chat1(@RequestParam(name = "msg") String msg) {
        return deepseekChatClient.prompt()
                .system("你是医生，只回答医学问题，其他问题时回答我不懂")
                .user(msg)
                .stream().content();
    }

    @GetMapping("/prompt/chat2")
    public Flux<ChatResponse> chat2(@RequestParam(name = "msg") String msg) {
        SystemMessage systemMessage = new SystemMessage("你是诗人，只写七律诗");
        UserMessage userMessage = new UserMessage(msg);
        Prompt prompt = new Prompt(userMessage, systemMessage);
        return deepseekChatModel.stream(prompt);
    }

    @GetMapping("/prompt/chat3")
    public Flux<String> chat3(@RequestParam(name = "msg") String msg) {
        SystemMessage systemMessage = new SystemMessage("你是诗人，只写七律诗");
        UserMessage userMessage = new UserMessage(msg);
        Prompt prompt = new Prompt(userMessage, systemMessage);
        return deepseekChatModel.stream(prompt)
                .map(response -> response.getResults().get(0).getOutput().getText());
    }

    @GetMapping("/prompt/chat4")
    public String chat4(@RequestParam(name = "msg") String msg) {
        AssistantMessage assistantMessage = deepseekChatClient.prompt()
                .user(msg + "明天天气情况")
                .call()
                .chatResponse()
                .getResult()
                .getOutput();
        return assistantMessage.getText();
    }

    @GetMapping("/prompt/chat5")
    public String chat5(@RequestParam(name = "msg") String msg) {
        String answer = deepseekChatClient.prompt()
                .user(msg + "明天天气情况")
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();
        String toolResponse = ToolResponseMessage.builder()
                .responses(List.of(new ToolResponseMessage.ToolResponse("1", "获得天气", msg)))
                .build().getText();
        return answer + toolResponse;
    }
}
