package com.hbnu.course22.demo.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

/**
 * 课件22-2 § 3.4 @ConditionalOnProperty 演示 Bean。
 *
 * 演示要点：
 * 1. 此 Bean 只有当 application.yml 中 myapp.feature.enabled=true 时才会被注册
 * 2. matchIfMissing=false 表示配置缺失时默认不生效（与课件 § 3.4 描述一致）
 * 3. 配合 application.yml 中 debug=true 启动可在控制台 CONDITIONS EVALUATION REPORT 中看到匹配结果
 */
@Service
@ConditionalOnProperty(name = "myapp.feature.enabled", havingValue = "true", matchIfMissing = false)
public class Demo4FeatureService {

    public String describe() {
        return "FeatureService 已激活：myapp.feature.enabled=true";
    }
}
