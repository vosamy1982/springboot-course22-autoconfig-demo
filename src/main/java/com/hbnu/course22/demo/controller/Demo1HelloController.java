package com.hbnu.course22.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 课件22-1 § 3.2 第一个 SB 项目演示 Controller。
 *
 * 演示要点：
 * 1. @RestController + @GetMapping 完全沿用 SpringMVC 课件 12 的写法，SB 没有发明新框架
 * 2. 启动后访问 http://localhost:8080/hello
 * 3. 用 mvn package 后 java -jar target/springboot-course22-autoconfig-demo-1.0.0.jar 同样可用
 */
@RestController
public class Demo1HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot!";
    }
}
