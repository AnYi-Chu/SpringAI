package com.atguigu.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class StreamOutputController {
    @Resource(name = "deepseekChatModel")
    private ChatModel deepseekChatModel;
    @Resource(name = "qwenChatModel")
    private ChatModel qwenChatModel;
    @Resource(name = "deepseekChatClient")
    private ChatClient deepseekChatClient;
    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;

    @GetMapping("/stream/chatflux")
    public Flux<String> chatflux(@RequestParam(name = "msg", defaultValue = "你是谁") String msg) {
        return deepseekChatModel.stream(msg);
    }

    @GetMapping("/stream/chatflux2")
    public Flux<String> chatflux2(@RequestParam(name = "msg", defaultValue = "你是谁") String msg) {
        return qwenChatModel.stream(msg);
    }

    @GetMapping("/stream/chatflux3")
    public Flux<String> chatflux3(@RequestParam(name = "msg", defaultValue = "你是谁") String msg) {
        return deepseekChatClient.prompt(msg).stream().content();
    }

    @GetMapping("/stream/chatflux4")
    public Flux<String> chatflux4(@RequestParam(name = "msg", defaultValue = "你是谁") String msg) {
        return qwenChatClient.prompt(msg).stream().content();
    }
}
