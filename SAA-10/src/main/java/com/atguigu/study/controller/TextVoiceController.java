package com.atguigu.study.controller;

import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioSpeechModel;
import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioSpeechOptions;
import jakarta.annotation.Resource;
import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.ai.audio.tts.TextToSpeechResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileOutputStream;
import java.util.UUID;

@RestController
public class TextVoiceController {
    @Resource
    private DashScopeAudioSpeechModel dashScopeAudioSpeechModel;

    public static final String BAILIAN_VOICE_MODEL = "cosyvoice-v3-flash";
    public static final String BAILIAN_VOICE_TIMBER = "longanyang"; // 音色

    @GetMapping("/t2v/voice")
    public String voice(@RequestParam(name = "msg", defaultValue = "我喜欢你") String msg) {
        DashScopeAudioSpeechOptions dashScopeAudioSpeechOptions = DashScopeAudioSpeechOptions.builder()
                .model(BAILIAN_VOICE_MODEL)
                .voice(BAILIAN_VOICE_TIMBER)
                .build();

        TextToSpeechResponse textToSpeechResponse = dashScopeAudioSpeechModel.call(new TextToSpeechPrompt(msg, dashScopeAudioSpeechOptions));

        byte[] bytes = textToSpeechResponse.getResult().getOutput();

        String filePath = UUID.randomUUID() + ".mp3";
        try (FileOutputStream fileOutputStream = new FileOutputStream(filePath)) {
            fileOutputStream.write(bytes);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return filePath;
    }
}
