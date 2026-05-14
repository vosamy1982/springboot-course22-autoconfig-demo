package com.hbnu.course22.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.ComponentScan;

/**
 * 课件22-2 § 3.2 @SpringBootApplication 拆解演示。
 *
 * 用三个底层注解手动组合，效果与 @SpringBootApplication 完全等价：
 *   ① @SpringBootConfiguration —— 等价 @Configuration，声明本类是配置类
 *   ② @EnableAutoConfiguration —— 启动自动配置机制
 *   ③ @ComponentScan          —— 扫描 Bean
 *
 * 演示要点：
 * 1. 停掉 DemoApplication，再启动本类，访问 http://localhost:8080/hello 与标准主类完全一样
 * 2. @ComponentScan(basePackages = "com.hbnu.course22.demo") 显式声明扫描范围（@SpringBootApplication 默认就是主类所在包）
 * 3. 证明 @SpringBootApplication 没有任何魔法，就是这三个注解的语法糖
 *
 * 注意：两个主类同名 main 共存于同一工程，IDE 中需切换 Run Configuration 选择启动哪一个。
 */
@SpringBootConfiguration
@EnableAutoConfiguration
@ComponentScan(basePackages = "com.hbnu.course22.demo")
public class Demo3SplitApplication {

    public static void main(String[] args) {
        SpringApplication.run(Demo3SplitApplication.class, args);
    }
}
