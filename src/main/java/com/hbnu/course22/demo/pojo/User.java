package com.hbnu.course22.demo.pojo;

import java.time.LocalDateTime;

/**
 * 课件22-2 § 3.4 @ConditionalOnMissingBean 演示用 DTO。
 *
 * 字段命名故意保留驼峰（registeredAt + isVip），便于演示自定义 ObjectMapper 后的 snake_case 输出差异。
 * 字段类型 LocalDateTime 用于演示 JavaTimeModule 注册前后的 JSON 序列化差异。
 */
public class User {

    private String userName;
    private LocalDateTime registeredAt;
    private boolean isVip;

    public User() {}

    public User(String userName, LocalDateTime registeredAt, boolean isVip) {
        this.userName = userName;
        this.registeredAt = registeredAt;
        this.isVip = isVip;
    }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public LocalDateTime getRegisteredAt() { return registeredAt; }
    public void setRegisteredAt(LocalDateTime registeredAt) { this.registeredAt = registeredAt; }

    public boolean isVip() { return isVip; }
    public void setVip(boolean vip) { isVip = vip; }
}
