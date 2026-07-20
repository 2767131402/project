package com.zhenglei.project.sensitive.aspect.chain;

import com.zhenglei.project.sensitive.annotation.SensitiveField;
import org.springframework.core.Ordered;

import java.util.List;

public interface SensitiveManageChain extends Ordered {
    Object sensitiveHand(Object source, SensitiveField[] meta, List<SensitiveManageChain> sortedChain);

    void setNextChain(SensitiveManageChain chain);
}
