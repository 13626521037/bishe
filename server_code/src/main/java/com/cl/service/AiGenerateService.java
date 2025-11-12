package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.AiGenerateEntity;
import com.cl.entity.view.AiGenerateView;
import com.cl.utils.PageUtils;

import java.util.List;
import java.util.Map;

/**
 * AI文本生成记录Service
 */
public interface AiGenerateService extends IService<AiGenerateEntity> {
    PageUtils queryPage(Map<String, Object> params);

    // 声明查询视图列表的方法（与其他Service保持一致）
    List<AiGenerateView> selectListView(Wrapper<AiGenerateEntity> wrapper);

}