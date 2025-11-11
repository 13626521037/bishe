package com.cl.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.entity.view.AiGenerateView;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;
import com.cl.dao.AiGenerateDao;
import com.cl.entity.AiGenerateEntity;
import com.cl.service.AiGenerateService;

@Service("aiGenerateService")
public class AiGenerateServiceImpl extends ServiceImpl<AiGenerateDao, AiGenerateEntity> implements AiGenerateService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<AiGenerateEntity> page = this.selectPage(
                new Query<AiGenerateEntity>(params).getPage(),
                new EntityWrapper<AiGenerateEntity>()
        );
        return new PageUtils(page);
    }

//    @Override
//    public List<AiGenerateView> selectListView(Wrapper<AiGenerateEntity> wrapper) {
//        return baseMapper.selectListView(wrapper);
//    }
}