package com.cl.controller;

import com.cl.utils.AlibabaAIUtil;
import com.cl.utils.R;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

/**
 * 阿里百炼AI接口控制器
 */
@RestController
@RequestMapping("/ai/bailian")
public class BailianController {

    /**
     * 文本生成接口
     */
    @RequestMapping("/generate")
    public R generateText(@RequestBody Map<String, String> params) {
        String prompt = params.get("prompt");
        if (prompt == null || prompt.trim().isEmpty()) {
            return R.error("请输入提示内容");
        }
        String result = AlibabaAIUtil.generateText(prompt);
        return R.ok().put("data", result);
    }
}