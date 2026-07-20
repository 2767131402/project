package com.zhenglei.project.sensitive.aspect.chain;

import com.zhenglei.project.sensitive.annotation.SensitiveField;
import com.zhenglei.project.sensitive.vo.Response;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ResponseManageChain implements SensitiveManageChain{

    private SensitiveManageChain nextChan;

    @Override
    public Object sensitiveHand(Object source, SensitiveField[] meta, List<SensitiveManageChain> sortedChain) {
        if(ObjectUtils.isEmpty(source)){
            return source;
        }
        //处理脱敏
        if(source instanceof Response){
            Response response = (Response) source;
            Object o = sortedChain.get(0).sensitiveHand(response.getData(), meta, sortedChain);
            response.setData(o);
            return response;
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
        return 3000;
    }
}
