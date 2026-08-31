package com.myblog.blog.controller;      // ① 这个类住在哪

import org.springframework.web.bind.annotation.GetMapping;    // ② 借用外部工具：GetMapping
import org.springframework.web.bind.annotation.RestController; // ③ 借用外部工具：RestController

@RestController                          // ④ 给类贴标签：这是"处理请求的类"
public class HelloController {          // ⑤ 定义一个类,和文件名必须一致

    @GetMapping("/")                    // ⑥ 给方法贴标签：GET 访问 / 时调用它
    public String home() {              // ⑦ 定义一个方法：返回字符串，名字叫 home
        return "欢迎来到我的博客...";    // ⑧ 方法干的事：把这句话交出去
    }                                   // ⑨ 方法结束
}                                       // ⑩ 类结束
//
// `@` 开头的叫 "注解"（Annotation）
// 注解写法是 "用 Spring 框架的推荐写法",可以很省事
// 注解本身不执行任何代码，它只是给代码贴的 "便利贴 / 说明书"。
// 真正的魔法是：Spring 启动时会扫描所有类，读懂这些便利贴，然后按照便利贴的意思替你干活
//给 `home()` 方法贴的便利贴，写着："**浏览器用 GET 方式访问 `/` 这个路径时，就调我这个方法**"。这一行就是" 路由映射 "
//
//
// BlogApplication.main() 开始执行
//   │
//   ├─ 1. 创建 Spring IoC 容器（一个存放所有对象的大仓库）
//   ├─ 2. 组件扫描：扫描 com.myblog.blog 包下所有类
//   │      → 发现 HelloController 有 @RestController 便利贴
//   │      → 按便利贴指示，把它创建成一个对象，存进容器（这个对象叫 Bean）
//   ├─ 3. 自动配置：检查 pom 里有哪些依赖，自动配好 Spring MVC 等
//   ├─ 4. 启动内嵌 Tomcat，让它监听 8080 端口
//   ├─ 5. 注册路由：把"@GetMapping("/") → home() 方法"登记到路由表
//   │
//   └─ 6. 程序进入"等待状态"——一直蹲在 8080 等请求进来
//            （所以运行后程序不会退出，这正是"服务器"该有的样子）
//
//- **Tomcat 只是第 4 步**。运行一个 Spring Boot 应用 = **创建 Spring 容器 + 扫描并装配你的类 + 自动配置 + 启动 Tomcat + 注册路由**，一整条流水线。
//- **那个 "组件扫描" 特别重要**：Spring 靠扫描发现你的类。这也是为什么**类必须放在 `com.myblog.blog` 这个包里**——`@SpringBootApplication` 就写在 `BlogApplication` 上，Spring 默认只扫描 "它所在包及其子包"。你之前问 "为什么不建在 java 目录下"，这就是实际后果：**放错地方，Spring 扫不到，Controller 就失灵**。
//这是 MVC，而且很标准。 MVC = Model（数据）- View（视图 / 页面）- Controller（接请求）。HelloController 就是其中的 C（控制器），后面会加 Model（Article）和 View（模板页面）。
//
//pom.xml 里声明：我要 spring-boot-starter-webmvc
//      ↓ Maven 照着菜单去中央仓库下载
//      ↓ 存进本地库房 C:\Users\...\.m2\repository
//      ↓ IDEA 把这些 jar 显示在左侧"外部库(External Libraries)"里
//   可以看到这里用的的两个外部工具就是这样
//
//## Spring 到底是什么？能不能没有？为什么会出现？
//
//**Spring = Java 世界的 "对象管家 + 全家桶"**。核心两件事：① IoC 容器（替你创建和管理对象，下面细讲）；② 一整套模块：Spring MVC（Web）、Spring Security（安全）、Spring Data（数据库）……
//
//**能不能没有？能。** 但现实是：Java 做后端，Spring 是绝对主流，中国互联网公司后端几乎清一色 Spring。你学 Java 打基础，绕不开它。类比 PHP 世界 "几乎都绕不开 Laravel/ThinkPHP"。
//
//**为什么会出现？** 1990 年代末 Java 做企业应用的标准是 **EJB**—— 极其笨重：要写一堆接口、一堆 XML 配置、部署复杂、难以测试，开发者苦不堪言。2002 年一个叫 Rod Johnson 的工程师写了本书，主张 "**轻量级容器 + 依赖注入**"：用普通的类（POJO）+ 简单的配置替代沉重的 EJB。这个思想太受欢迎，演变成了 Spring，最终把 EJB 挤下神坛。**一句话：Spring 的出现是为了解决 "Java 企业开发太痛苦" 的问题。**
//
//





