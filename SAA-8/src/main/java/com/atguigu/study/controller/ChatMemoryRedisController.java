package com.atguigu.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
public class ChatMemoryRedisController {
    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;

    @GetMapping("/chatmemory/chat")
    public String chat(@RequestParam(name = "msg") String msg,
                       @RequestParam(name = "userId") String userId) {
        return qwenChatClient.prompt(msg).advisors(advisorSpec ->
                advisorSpec.param(CONVERSATION_ID, userId)).call().content();
    }
}
