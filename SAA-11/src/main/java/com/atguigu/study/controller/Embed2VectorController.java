package com.atguigu.study.controller;

import com.alibaba.cloud.ai.dashscope.embedding.DashScopeEmbeddingOptions;
import jakarta.annotation.Resource;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingRequest;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Embed2VectorController {
    @Resource
    private EmbeddingModel embeddingModel;
    @Resource
    private VectorStore vectorStore;

    @GetMapping("/text2embed")
    public EmbeddingResponse text2Embed(@RequestParam(name = "msg") String msg) {
        return embeddingModel.call(new EmbeddingRequest(
                List.of(msg), DashScopeEmbeddingOptions.builder().withModel("text-embedding-v3").build()));
    }

    @GetMapping("/embed2vector/add")
    public void add() {
        List<Document> documents = List.of(new Document("我爱你"),
                new Document("你爱我"));
        vectorStore.add(documents);
    }

    @GetMapping("/text2embed/get")
    public List getAll(@RequestParam(name = "msg") String msg) {
        SearchRequest searchRequest = SearchRequest.builder().query(msg).topK(2).build();
        return vectorStore.similaritySearch(searchRequest);
    }
}
