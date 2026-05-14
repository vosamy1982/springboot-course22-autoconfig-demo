package com.hbnu.course22.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 课件22-1 § 3.2 第一个 Spring Boot 项目的标准主类。
 *
 * 演示要点：
 * 1. @SpringBootApplication 一个注解等于 SSM 时代三个配置类（RootConfig / WebMvcConfig / WebInitializer）
 * 2. SpringApplication.run 内部启动了内嵌 Tomcat、注册了 DispatcherServlet、扫描了 Controller
 * 3. 启动后访问 http://localhost:8080/hello 与 http://localhost:8080/demo5/user 验证
 *
 * 启动方式：右键 Run 或 mvn spring-boot:run；打 jar 验证：mvn package + java -jar target/*.jar
 */
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
