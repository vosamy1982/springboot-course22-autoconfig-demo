package com.hbnu.course22.demo.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 课件22-2 § 3.4 自定义 ObjectMapper，覆盖 JacksonAutoConfiguration 提供的默认 Bean。
 *
 * 关键机制：
 *   JacksonAutoConfiguration 内部的 @Bean ObjectMapper 上有 @ConditionalOnMissingBean ——
 *   一旦容器里已经有 ObjectMapper（本类提供的），自动配置就退让。
 *
 * 教学技巧：
 *   ① 注释掉下方 @Bean 启动，访问 /demo5/user，观察默认输出
 *   ② 取消注释再启动，观察 snake_case + ISO 时间格式
 *   ③ 启动时加 --debug 在 CONDITIONS EVALUATION REPORT 里搜 JacksonAutoConfiguration 看条件匹配的 Negative 行
 */
@Configuration
public class Demo5JacksonConfig {

    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }
}
