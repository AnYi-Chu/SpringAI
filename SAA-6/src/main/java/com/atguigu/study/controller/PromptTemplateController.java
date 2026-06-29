package com.atguigu.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;

@RestController
public class PromptTemplateController {
    @Resource(name = "deepseekChatModel")
    private ChatModel deepseekChatModel;
    @Resource(name = "deepseekChatClient")
    private ChatClient deepseekChatClient;
    @Value("classpath:prompttemplate/atguigu-template.md")
    private org.springframework.core.io.Resource userTemplate;

    @GetMapping("/prompttemplate/chat")
    public Flux<String> chat(@RequestParam(name = "topic") String topic,
                             @RequestParam(name = "output_format") String output_format,
                             @RequestParam(name = "wordCount") String wordCount) {
        PromptTemplate promptTemplate = new PromptTemplate(
                "" + "讲一个关于{topic}的乐府诗" + "以{output_format}格式输出" + "字数是{wordCount}");
        Prompt prompt = promptTemplate.create(
                Map.of("topic", topic, "output_format", output_format, "wordCount", wordCount));
        return deepseekChatClient.prompt(prompt).stream().content();
    }

    @GetMapping("/prompttemplate/chat2")
    public Flux<String> chat2(@RequestParam(name = "topic") String topic,
                              @RequestParam(name = "output_format") String output_format,
                              @RequestParam(name = "wordCount") String wordCount) {
        PromptTemplate promptTemplate = new PromptTemplate(userTemplate);
        Prompt prompt = promptTemplate.create(
                Map.of("topic", topic, "output_format", output_format, "wordCount", wordCount));
        return deepseekChatClient.prompt(prompt).stream().content();
    }

    @GetMapping("/prompttemplate/chat3")
    public String chat3(@RequestParam(name = "sysTopic") String sysTopic,
                        @RequestParam(name = "userTopic") String userTopic) {
        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate("你是{sysTopic}助手，只回答{sysTopic}问题");
        Message systemPromptTemplateMessage = systemPromptTemplate.createMessage(Map.of("sysTopic", sysTopic));
        PromptTemplate promptTemplate = new PromptTemplate("解释{userTopic}");
        Message promptTemplateMessage = promptTemplate.createMessage(Map.of("userTopic", userTopic));
        Prompt prompt = new Prompt(List.of(systemPromptTemplateMessage, promptTemplateMessage));
        return deepseekChatClient.prompt(prompt).call().content();
    }

    @GetMapping("/prompttemplate/chat4")
    public String chat4(@RequestParam(name = "msg") String msg) {
        SystemMessage systemMessage = new SystemMessage("你是物理学家，不回答非专业问题");
        UserMessage userMessage = new UserMessage(msg);
        Prompt prompt = new Prompt(List.of(systemMessage, userMessage));
        return deepseekChatModel.call(prompt).getResult().getOutput().getText();
    }

    @GetMapping("/prompttemplate/chat5")
    public Flux<String> chat5(@RequestParam(name = "msg") String msg) {
        return deepseekChatClient.prompt()
                .system("你是数学家，不回答非专业问题")
                .user(msg)
                .stream().content();
    }
}
