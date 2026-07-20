package com.zhenglei.project.sensitive.aspect;

import com.zhenglei.project.sensitive.annotation.SensitiveMethod;
import com.zhenglei.project.sensitive.aspect.chain.SensitiveManageChain;
import org.apache.commons.lang3.ObjectUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Aspect
@Component
public class SensitiveAspect {

    @Autowired
    private List<SensitiveManageChain> chainList;

    @Around("@annotation(com.zhenglei.project.sensitive.annotation.SensitiveMethod)")
    public Object desensitize(ProceedingJoinPoint joinPoint) throws Throwable {
        // 获取目标方法的签名
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        SensitiveMethod annotation = method.getAnnotation(SensitiveMethod.class);
        // 执行原方法
        Object result = joinPoint.proceed();
        if(ObjectUtils.isEmpty(result)){
            return result;
        }
        List<SensitiveManageChain> sortedChain = chainList.stream().sorted(Comparator.comparing(Ordered::getOrder)).collect(Collectors.toList());
        for (int i = 0; i < sortedChain.size() - 1; i++) {
            sortedChain.get(i).setNextChain(sortedChain.get(i+1));
        }
        return sortedChain.get(0).sensitiveHand(result,annotation.meta(),sortedChain);
    }
}
