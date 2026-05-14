package com.hbnu.course22.demo.controller;

import com.hbnu.course22.demo.service.Demo4FeatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 课件22-2 § 3.4 @ConditionalOnProperty 行为观察 Controller。
 *
 * 演示要点：
 * 1. 注入用 required=false，避免 Bean 未生效时启动直接失败
 * 2. application.yml 把 myapp.feature.enabled 切换为 true/false，重启观察 /demo4/feature 端点输出
 * 3. 启动加 --debug 可在 CONDITIONS EVALUATION REPORT 看到这条规则的 Positive/Negative match
 */
@RestController
public class Demo4FeatureController {

    @Autowired(required = false)
    private Demo4FeatureService featureService;

    @GetMapping("/demo4/feature")
    public String describe() {
        if (featureService == null) {
            return "FeatureService 未激活：当前 myapp.feature.enabled != true，@ConditionalOnProperty 不满足，Bean 没装";
        }
        return featureService.describe();
    }
}
