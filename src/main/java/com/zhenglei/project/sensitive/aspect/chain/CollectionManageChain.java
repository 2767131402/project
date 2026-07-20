package com.zhenglei.project.sensitive.aspect.chain;

import com.zhenglei.project.sensitive.annotation.SensitiveField;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

@Component
public class CollectionManageChain implements SensitiveManageChain{

    private SensitiveManageChain nextChan;

    @Override
    public Object sensitiveHand(Object source, SensitiveField[] meta, List<SensitiveManageChain> sortedChain) {
        if(ObjectUtils.isEmpty(source)){
            return source;
        }
        //处理脱敏
        if(source instanceof Collection){
            Collection collection = (Collection)source;
            collection.forEach(o->{
                if(ObjectUtils.isNotEmpty(o)){
                    o = sortedChain.get(0).sensitiveHand(o, meta, sortedChain);
                }
            });
            return source;
        } else {
            return ObjectUtils.isEmpty(nextChan) ? source : nextChan.sensitiveHand(source,meta,sortedChain);
        }
    }

    @Override
    public void setNextChain(SensitiveManageChain chain) {
        this.nextChan = chain;
    }

    @Override
    public int getOrder() {
        return 1000;
    }
}
