package com.atguigu.study.config;

import cn.hutool.crypto.SecureUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.data.redis.core.RedisTemplate;

import java.nio.charset.Charset;
import java.util.List;

@Configuration
public class InitVectorDatabaseConfig {
    @Autowired
    private VectorStore vectorStore;
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    @Value("classpath:ops.txt")
    private Resource resource;

    @PostConstruct
    public void init() {
        TextReader textReader = new TextReader(resource);
        textReader.setCharset(Charset.defaultCharset());
        List<Document> documents = new TokenTextSplitter().transform(textReader.read());
//        vectorStore.add(documents);
        String source = (String) textReader.getCustomMetadata().get("source");
        String texHash = SecureUtil.md5(source);
        String redisKey = "vector-xxx:" + texHash;
        Boolean b = redisTemplate.opsForValue().setIfAbsent(redisKey, "1");
        if (Boolean.TRUE.equals(b)) {
            vectorStore.add(documents);
        } else {
            System.out.println("向量已存在");
        }
    }
}
