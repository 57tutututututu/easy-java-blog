package com.myblog.blog.controller;

import com.myblog.blog.model.Article;
import com.myblog.blog.repository.ArticleRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller//使用这个注解且函数返回类型是string，Spring就会当模版名渲染
public class ArticleController {

    private final ArticleRepository repository;

    // ★ 这就是真实的依赖注入！容器会自动 new ArticleRepository 递进来,不用手动new对象

    public ArticleController(ArticleRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/articles")
    //路由映射注解。" 当浏览器用 GET 方法访问 /articles 这个路径时，调用下面这个方法
    public String list(Model model) {//返回类型是字符串（这里返回的是模板名）
        //Model 是 Spring 提供的一个临时的 "数据传递袋"。每次有请求进来，Spring 就给你一个新袋子；
        // Controller 往里面放数据，模板从里面取数据，请求处理完袋子就扔了。
        List<Article> articles = repository.findAll();  // 从"仓库"拿数据
        model.addAttribute("articles", articles);
        //往袋子里放一个数据，并给它贴个标签叫articles。模板里用 `${articles}` 就可以按标签取。

        return "article-list";
        //Spring 的约定：返回的字符串 = templates 目录下的模板文件名（不加 .html）。
        //所以 Spring 去 templates 目录找 article-list.html，用数据袋里的数据渲染，生成完整 HTML 发给浏览器。
    }
}
//注意这次用的是 **`@Controller`**（不是 `@RestController`）—— 区别：
// `@Controller` 的方法返回的是 "**模板名**"，Spring 会去渲染对应的 HTML 页面；
// `@RestController` 返回的是 "**纯数据**"，直接写进响应体。
// 想返回页面 → `@Controller`；想返回 JSON / 接口 → `@RestController`。


//流程：
//① 你在浏览器地址栏输入 http://localhost:8080/articles，按回车
//    【干活的：浏览器】
//② 浏览器把"我要用 GET 方法访问 /articles"包装成一个 HTTP 请求，
//    发到你电脑的 8080 端口
//    【干活的：浏览器】
//③ 内嵌的 Tomcat（第3课讲过，住在你程序里）一直在 8080 蹲守，
//    收到请求，一看：这是发给 /articles 的
//    【干活的：Tomcat】
//④ Tomcat 把请求转交给 Spring 框架
//    Spring 里有个"总调度"（学名 DispatcherServlet，前端控制器），
//    所有请求都先到它这儿，再由它分发给具体的人
//    【干活的：Spring MVC】
//⑤ 总调度查"路由表"：/articles 登记给了谁？
//    → 找到 ArticleController 里的 list() 方法
//    【干活的：Spring MVC】
//⑥ 调 list() 之前，Spring 把需要的东西准备好（依赖注入）：
//    - list() 的参数要 Model → 现场造一个新数据袋
//    - ArticleController 要 ArticleRepository → 从容器里取（启动时就造好的那个）
//    【干活的：Spring 容器】
//⑦ ★ 终于执行你写的代码：
//    repository.findAll()                      → 从内存列表拿出 3 篇文章
//    model.addAttribute("articles", 列表)      → 塞进数据袋，贴标签 articles
//    return "article-list"                     → 告诉 Spring：用这个模板
//    【干活的：你的代码】
//⑧ Spring 收到模板名 "article-list"
//    → 去 src/main/resources/templates 目录找到 article-list.html
//    【干活的：Spring MVC】
//⑨ Thymeleaf 引擎渲染模板：
//    th:each 循环 3 遍 → 生成 3 个 <li>
//    th:text 把每篇文章的真实标题、内容填进去
//    → 得到一份完整的、填满数据的 HTML
//    【干活的：Thymeleaf】
//⑩ 完整的 HTML 字符串交给 Spring
//⑪ Spring 把它包装成 HTTP 响应，交回给 Tomcat
//    【干活的：Spring + Tomcat】
//⑫ Tomcat 把响应发回浏览器
//⑬ 浏览器收到 HTML，解析、排版、渲染
//    → 你在屏幕上看到 3 篇文章的列表
//    【干活的：浏览器】


//Spring MVC 是 Spring 家族里 "专门管 Web 请求" 的模块（MVC 就是 Model-View-Controller）。
//Spring 容器（IoC 容器）是 "对象的管家"—— 它管的是对象本身，跟 Web 请求无关。
//1. **扫描**：启动时找到所有挂了牌子的类（`@Controller`、`@Service`、`@Repository`……）
//2. **造对象**：把这些类 `new` 成对象（叫 Bean）
//3. **喂依赖**：谁需要谁，就自动造好递进去（依赖注入）
//4. **保管**：对象都登记在仓库里，默认只造一份（单例），整个应用周期都活着
//5. **发放**：谁要用，就从仓库拿（比如你的 `ArticleController` 里的 `repository` 就是容器给的）

//Model 属于 Spring MVC，跟容器没关系。因为 Model 是 "处理这一次请求时，临时装数据的袋子"
// 它是请求处理逻辑的一部分，每个请求新造一个、用完整就扔，跟" 常驻的对象仓库 " 完全是两个层面。




//Tomcat 是 Maven 按你的购物单，从网上 "捎带" 下载下来的一个 jar 库。
//你在 pom.xml 里声明：我要 spring-boot-starter-webmvc
//        ↓（Maven 开工）
//Maven 去"中央仓库"（网上的公共仓库）下载 starter-webmvc
//        ↓
//这个 starter 内部又依赖 Tomcat（tomcat-embed-core 等）
//        ↓
//Maven 把 Tomcat 也一起下载到本地仓库
//        ↓
//IDEA 的"外部库"里你就能看到 tomcat-embed-core
//第一次建项目Maven必须联网才能从网上的中央仓库下载东西


//2002 年，一个叫 **Rod Johnson** 的工程师写了本书《Expert One-on-One J2EE Design and Development》，提出一套革命性思想：
//- **轻量级**：用最普通的 Java 类（POJO）+ 简单的依赖注入，替代沉重的 EJB
//- **控制反转（IoC）**：对象的创建和依赖关系交给容器，你的代码只关心业务逻辑
//**可测试性**：脱离重型服务器也能跑、能测
//这套思想太受欢迎，演变成了 Spring 框架，并最终把 EJB 挤下神坛。

//**Thymeleaf 是一个 "模板引擎",把 "模板（带指令的 HTML）" 和 "数据" 结合，生成最终的 HTML 页面。
//语法就是 `th:` 开头的属性 + `${...}` 表达式
//Spring MVC 的 Controller 返回模板名（`return "article-list"`），Thymeleaf 就自动去 `templates` 目录找对应文件，用 Model 数据袋里的数据渲染。
//Java Web 早期用的是 **JSP**（把 Java 代码嵌在 HTML 里），缺点：浏览器打不开、容易写烂、难维护。Thymeleaf 是更现代的 "服务端渲染" 方案，干净、HTML 友好。
//Thymeleaf 的 `th:text` **默认会对特殊字符转义**（`<` 变成 `&lt;`）—— 这是它**天生防 XSS** 的原因。
// 如果换成 `th:utext`（不转义），往数据里塞一段 `<script>` 就能在别人浏览器里执行,导致xss漏洞