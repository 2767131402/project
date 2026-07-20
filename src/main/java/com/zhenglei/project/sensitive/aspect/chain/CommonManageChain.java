package com.zhenglei.project.sensitive.aspect.chain;

import com.zhenglei.project.sensitive.annotation.SensitiveField;
import com.zhenglei.project.sensitive.utils.SensitiveUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.List;

@Slf4j
@Component
public class CommonManageChain implements SensitiveManageChain{

    private SensitiveManageChain nextChan;

    @Override
    public Object sensitiveHand(Object source, SensitiveField[] meta, List<SensitiveManageChain> sortedChain) {
        if(ObjectUtils.isEmpty(source)){
            return source;
        }
        //处理脱敏
        Field[] fields = source.getClass().getDeclaredFields();
        if(fields.length <= 0){
            return source;
        }else{
            for (Field field : fields) {
                try {
                    field.setAccessible(true);
                    Object value = field.get(source);
                    if(value instanceof String) {
                        if (field.isAnnotationPresent(SensitiveField.class)) {
                            SensitiveField annotation = field.getAnnotation(SensitiveField.class);
                            String sensitiveValue = SensitiveUtils.sensitive(value, annotation.value());
                            field.set(source, sensitiveValue);
                        }
                    } else {
                        if(ObjectUtils.isNotEmpty(value)){
                            sortedChain.get(0).sensitiveHand(value, meta, sortedChain);
                        }
                    }
                } catch (Exception e) {
                    log.error("error:{}", e);
                }
            }
            return source;
        }
    }

    @Override
    public void setNextChain(SensitiveManageChain chain) {
        this.nextChan = chain;
    }

    @Override
    public int getOrder() {
        return Integer.MAX_VALUE;
    }
}
