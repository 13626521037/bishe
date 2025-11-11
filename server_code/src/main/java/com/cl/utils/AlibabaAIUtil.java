package com.cl.utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper; // 项目通常已有Jackson依赖（若没有可替换为JSON手动拼接）
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 阿里百炼AI工具类（纯原生实现，无第三方SDK依赖）
 */
public class AlibabaAIUtil {
    private static final Logger logger = LoggerFactory.getLogger(AlibabaAIUtil.class);
    // API配置
    private static final String API_URL = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";
    private static final String API_KEY = "sk-feeabf9d69464d36a18e314312290cc2"; // 你的API Key
    private static final String MODEL = "qwen-turbo";
    private static final ObjectMapper objectMapper = new ObjectMapper(); // 若项目无Jackson，可手动拼接JSON字符串

    /**
     * 生成文本（纯HTTP请求实现）
     */
    public static String generateText(String prompt) {
        if (prompt == null || prompt.trim().isEmpty()) {
            return "输入内容不能为空";
        }

        HttpURLConnection conn = null;
        try {
            // 1. 创建HTTP连接
            URL url = new URL(API_URL);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true); // 允许输出
            conn.setConnectTimeout(5000); // 连接超时
            conn.setReadTimeout(10000); // 读取超时

            // 2. 设置请求头
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + API_KEY);

            // 3. 构建请求体（JSON格式）
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", MODEL);

            Map<String, String> input = new HashMap<>();
            input.put("prompt", prompt);
            requestBody.put("input", input);

            Map<String, String> parameters = new HashMap<>();
            parameters.put("result_format", "text");
            requestBody.put("parameters", parameters);

            // 转换为JSON字符串（若没有Jackson，可手动拼接：String jsonBody = "{\"model\":\"qwen-turbo\",...}";）
            String jsonBody = objectMapper.writeValueAsString(requestBody);

            // 4. 发送请求
            try (OutputStream os = conn.getOutputStream()) {
                byte[] inputBytes = jsonBody.getBytes(StandardCharsets.UTF_8);
                os.write(inputBytes, 0, inputBytes.length);
            }

            // 5. 读取响应
            int responseCode = conn.getResponseCode();
            if (responseCode == 200) { // 成功响应
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        response.append(line);
                    }
                    // 解析响应JSON（提取output.text）
                    Map<?, ?> responseMap = objectMapper.readValue(response.toString(), Map.class);
                    Map<?, ?> output = (Map<?, ?>) responseMap.get("output");
                    if (output != null && output.containsKey("text")) {
                        return output.get("text").toString();
                    } else {
                        logger.error("响应格式异常: {}", response.toString());
                        return "生成结果解析失败";
                    }
                }
            } else {
                // 错误响应处理
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getErrorStream(), StandardCharsets.UTF_8))) {
                    StringBuilder error = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        error.append(line);
                    }
                    logger.error("API调用失败，状态码: {}, 错误信息: {}", responseCode, error.toString());
                    return "API调用失败（状态码：" + responseCode + "）";
                }
            }
        } catch (Exception e) {
            logger.error("生成文本异常", e);
            return "生成内容失败，请稍后重试";
        } finally {
            if (conn != null) {
                conn.disconnect(); // 关闭连接
            }
        }
    }
}