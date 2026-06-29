package com.atguigu.study.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class WeatherService {
    @Tool(description = "根据城市获得当地天气")
    public String getWeatherByCity(String city) {
        Map<String, String> map = Map.of(
                "北京", "晴天",
                "上海", "阴天");
        return map.getOrDefault(city, "未找到相关信息");
    }
}
