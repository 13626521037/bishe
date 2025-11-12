package com.cl.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;

import com.cl.entity.view.AiGenerateView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.entity.AiGenerateEntity;
import com.cl.service.AiGenerateService;
import com.cl.utils.AlibabaAIUtil;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

/**
 * AI文本生成
 * 后端接口
 */
@RestController
@RequestMapping("/ai/generate")
public class AiGenerateController {
    @Autowired
    private AiGenerateService aiGenerateService;

    /**
     * 生成文本
     */
    @RequestMapping("/create")
    public R generateText(@RequestBody Map<String, String> params, HttpServletRequest request) {
        String prompt = params.get("prompt");
        if (prompt == null || prompt.trim().isEmpty()) {
            return R.error("提示词不能为空");
        }

        try {
            // 调用阿里百炼AI工具类生成文本
            String result = AlibabaAIUtil.generateText(prompt);

            // 保存生成记录（仅登录用户）
            Object userIdObj = request.getSession().getAttribute("userId");
            if (userIdObj != null) {
                AiGenerateEntity record = new AiGenerateEntity();
                record.setPrompt(prompt);
                record.setResult(result);
                record.setUserid((Long) userIdObj);
                record.setCreatetime(new Date());
                aiGenerateService.insert(record);
            }

            return R.ok().put("data", result);
        } catch (Exception e) {
            return R.error("生成失败：" + e.getMessage());
        }
    }

    /**
     * 生成记录列表（分页）
     */
    @RequestMapping("/history")
    public R history(@RequestParam Map<String, Object> params, HttpServletRequest request) {
        Long userId = (Long) request.getSession().getAttribute("userId");
        if (userId == null) {
            return R.error("请先登录");
        }

        EntityWrapper<AiGenerateEntity> ew = new EntityWrapper<>();
        ew.eq("userid", userId)
                .orderBy("createtime", false);

        // 查询视图列表（参考ShangpinxinxiController的selectListView用法）
        List<AiGenerateView> historyList = aiGenerateService.selectListView(ew);
        return R.ok().put("data", historyList);
    }

    /**
     * 删除生成记录
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids, HttpServletRequest request) {
        Long userId = (Long) request.getSession().getAttribute("userId");
        if (userId == null) {
            return R.error("请先登录");
        }

        // 仅能删除自己的记录
        EntityWrapper<AiGenerateEntity> ew = new EntityWrapper<>();
        ew.eq("userid", userId).in("id", ids);
        aiGenerateService.delete(ew);
        return R.ok();
    }
}