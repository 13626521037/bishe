package com.cl.service;

import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.AiGenerateEntity;
import com.cl.utils.PageUtils;
import java.util.Map;

/**
 * AI文本生成记录Service
 */
public interface AiGenerateService extends IService<AiGenerateEntity> {
    PageUtils queryPage(Map<String, Object> params);
}