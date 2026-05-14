package com.hbnu.course22.demo.controller;

import com.hbnu.course22.demo.pojo.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * 课件22-2 § 3.4 @ConditionalOnMissingBean 演示 Controller。
 *
 * 演示要点：
 * 1. 默认配置下，注释掉 Demo5JacksonConfig 中的 @Bean，输出为：
 *    {"userName":"alice","registeredAt":[2026,5,14,10,30],"vip":true}     ← 驼峰 + 数组时间
 * 2. 启用 Demo5JacksonConfig 中的自定义 ObjectMapper 后，输出变为：
 *    {"user_name":"alice","registered_at":"2026-05-14T10:30:00","vip":true}  ← snake_case + ISO 字符串
 * 3. 这背后就是 @ConditionalOnMissingBean 让 Spring Boot 默认 ObjectMapper 退让给你的版本
 */
@RestController
public class Demo5UserController {

    @GetMapping("/demo5/user")
    public User sample() {
        return new User("alice", LocalDateTime.of(2026, 5, 14, 10, 30), true);
    }
}
