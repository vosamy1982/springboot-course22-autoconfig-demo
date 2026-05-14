# 课件22 教师演示工程 - 运行与部署指引

本工程演示课件22 两个课时的全部知识点。建议按以下顺序课堂演示。

## 一、案例 1 - 5 分钟跑通第一个 SB 项目（课件22-1 § 3.2）

IDE 中右键 `DemoApplication.main` → Run，控制台出现 SB Banner + `Started DemoApplication`。

浏览器访问：
- http://localhost:8080/hello → `Hello, Spring Boot!`

**关键观察**：启动日志中"Tomcat initialized with port 8080"行——我们没装 Tomcat，它自己起来了。

### fat jar 部署验证（课件22-1 § 3.4）

```bash
mvn clean package
# 生成 target/springboot-course22-autoconfig-demo-1.0.0.jar （约 20MB）

java -jar target/springboot-course22-autoconfig-demo-1.0.0.jar
# 与 IDE 启动效果完全一致
```

可以 `jar tf target/*.jar | head -30` 查看 fat jar 内含 Tomcat 与所有依赖。

## 二、案例 2 - starter 依赖管理（课件22-1 § 3.3）

```bash
mvn dependency:tree
```

对照预生成版本 `tools/demo2-dep-tree.txt`，重点讲：
- 一行 starter 引入 15+ jar
- 所有版本号由父 POM BOM 锁定
- Tomcat 是 starter 间接依赖
- spring-boot-autoconfigure.jar 内含 AutoConfiguration.imports 清单文件

## 三、案例 3 - @SpringBootApplication 拆解（课件22-2 § 3.2）

1. 先停掉 `DemoApplication`
2. 右键 `Demo3SplitApplication.main` → Run
3. 同样访问 http://localhost:8080/hello，结果一致

**讲解**：`@SpringBootApplication = @SpringBootConfiguration + @EnableAutoConfiguration + @ComponentScan`。
合一注解只是语法糖。

## 四、案例 4 - @ConditionalOnProperty 开关（课件22-2 § 3.4）

`application.yml` 中 `myapp.feature.enabled` 初始为 `false`：

- http://localhost:8080/demo4/feature → "FeatureService 未激活..."

修改为 `true` 后重启：

- http://localhost:8080/demo4/feature → "FeatureService 已激活：myapp.feature.enabled=true"

启动加 `--debug` 或保持 `debug: true`，控制台 `CONDITIONS EVALUATION REPORT` 中搜
`Demo4FeatureService` 看 Positive/Negative match 详情。

## 五、案例 5 - @ConditionalOnMissingBean 覆盖默认 ObjectMapper（课件22-2 § 3.4）

1. **第一次演示**：把 `Demo5JacksonConfig` 中 `@Bean` 注释掉，启动后访问
   - http://localhost:8080/demo5/user
   - 输出：`{"userName":"alice","registeredAt":[2026,5,14,10,30,0],"vip":true}`
2. **第二次演示**：恢复 `@Bean`，重启访问同一端点
   - 输出：`{"user_name":"alice","registered_at":"2026-05-14T10:30:00","vip":true}`

**讲解**：JacksonAutoConfiguration 的 `@Bean ObjectMapper` 上有 `@ConditionalOnMissingBean`，
我们一旦定义自己的 ObjectMapper Bean，自动配置就让位。这就是"约定优于配置但不剥夺自定义权"。

## 六、附：清除 --debug 报告

若控制台 `CONDITIONS EVALUATION REPORT` 干扰演示，把 `application.yml` 中 `debug: true` 改为 `false`。
