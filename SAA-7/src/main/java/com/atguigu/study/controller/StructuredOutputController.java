package com.atguigu.study.controller;

import com.atguigu.study.records.Student;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.function.Consumer;

@RestController
public class StructuredOutputController {
    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;

    @GetMapping("/structuredoutputcontroller/chat")
    public Student chat(@RequestParam(name = "name") String name,
                        @RequestParam(name = "sex") String sex) {
        return qwenChatClient.prompt().user(new Consumer<ChatClient.PromptUserSpec>() {
            @Override
            public void accept(ChatClient.PromptUserSpec promptUserSpec) {
                promptUserSpec.text("学号1，我是{name}，性别是{sex}")
                        .param("name", name)
                        .param("sex", sex);
            }
        }).call().entity(Student.class);
    }

    @GetMapping("/structuredoutputcontroller/chat2")
    public Student chat2(@RequestParam(name = "name") String name,
                         @RequestParam(name = "sex") String sex) {
        String str = """
                学号1，我是{name}，性别是{sex}
                """;
        return qwenChatClient.prompt().user(promptUserSpec -> promptUserSpec.text(str)
                .param("name", name)
                .param("sex", sex)).call().entity(Student.class);
    }
}
