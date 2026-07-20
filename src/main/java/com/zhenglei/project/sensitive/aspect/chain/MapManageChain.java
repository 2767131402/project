package com.zhenglei.project.sensitive.aspect.chain;

import com.zhenglei.project.sensitive.annotation.SensitiveField;
import com.zhenglei.project.sensitive.enums.SensitiveType;
import com.zhenglei.project.sensitive.utils.SensitiveUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class MapManageChain implements SensitiveManageChain{

    private SensitiveManageChain nextChan;

    @Override
    public Object sensitiveHand(Object source, SensitiveField[] meta, List<SensitiveManageChain> sortedChain) {
        if(ObjectUtils.isEmpty(source)){
            return source;
        }
        //处理脱敏
        if(source instanceof HashMap){
            if(meta.length <= 0){
                return source;
            }
            Map<String, SensitiveField> fieldMap = SensitiveUtils.transMeta(meta);
            HashMap map = (HashMap) source;
            HashMap data = new HashMap();
            map.forEach((k, v) ->{
                data.put(k, v);
                if(v instanceof String){
                    if(fieldMap.containsKey(k)){
                        SensitiveField sensitiveField = fieldMap.get(k);
                        String sensitiveValue = SensitiveUtils.sensitive(v, sensitiveField.value());
                        data.put(k, sensitiveValue);
                        String kStart = ((String) k).substring(0,1);
                        String encKey = String.format("%s%s%s", sensitiveField.encPrefix(),kStart.toUpperCase(), ((String) k).substring(1));
                        data.put(encKey, v);
                    }
                }else{
                    if(ObjectUtils.isNotEmpty(v)) {
                        Object o = sortedChain.get(0).sensitiveHand(v, meta, sortedChain);
                        data.put(k, o);
                    }
                }
            });
            return data;
        } else {
            return ObjectUtils.isEmpty(nextChan) ? source : nextChan.sensitiveHand(source, meta, sortedChain);
        }
    }

    @Override
    public void setNextChain(SensitiveManageChain chain) {
        this.nextChan = chain;
    }

    @Override
    public int getOrder() {
        return 2000;
    }
}
