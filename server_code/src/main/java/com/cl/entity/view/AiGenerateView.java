package com.cl.entity.view;

import com.cl.entity.AiGenerateEntity;
import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.io.Serializable;

/**
 * AI文本生成记录
 * 后端返回视图实体辅助类
 * （通常用于关联表查询或自定义字段返回）
 * @author
 * @email
 * @date 2024-xx-xx
 */
@TableName("ai_generate")
public class AiGenerateView extends AiGenerateEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    public AiGenerateView() {
    }

    public AiGenerateView(AiGenerateEntity aiGenerateEntity) {
        try {
            // 将实体类属性复制到视图类
            BeanUtils.copyProperties(this, aiGenerateEntity);
        } catch (IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
}