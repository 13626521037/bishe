package com.cl.dao;

import com.cl.entity.AiGenerateEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.AiGenerateView;

/**
 * AI文本生成记录
 *
 * @author
 * @email
 * @date 2024-xx-xx
 */
public interface AiGenerateDao extends BaseMapper<AiGenerateEntity> {

//    List<AiGenerateView> selectListView(@Param("ew") Wrapper<AiGenerateEntity> wrapper);

    List<AiGenerateView> selectListView(Pagination page, @Param("ew") Wrapper<AiGenerateEntity> wrapper);

    AiGenerateView selectView(@Param("ew") Wrapper<AiGenerateEntity> wrapper);

    // 声明查询视图列表的方法（与Service层对应）
    List<AiGenerateView> selectListView(@Param("ew") Wrapper<AiGenerateEntity> wrapper);
}