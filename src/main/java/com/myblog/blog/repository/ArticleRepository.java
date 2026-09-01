package com.myblog.blog.repository;

import com.myblog.blog.model.Article;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;


//`@Controller`处理 HTTP 请求的类  控制层（前台）`
// @Service`业务逻辑的类  业务层（后厨）`
// @Repository`管数据库的类  数据访问层（仓库）`
// @Component`其他通用组件 通用

@Repository //这个注解说明这是一个管数据库的类（数据访问层）
public class ArticleRepository {

    private final JdbcTemplate jdbc;

    // 依赖注入：Spring 把 JdbcTemplate 递进来（它内部帮你管理数据库连接）
    public ArticleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // 查询所有文章（按 id 倒序，最新的在前）
    public List<Article> findAll() {
        return jdbc.query("SELECT id, title, content FROM article ORDER BY id DESC",
                (rs, rowNum) -> new Article(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("content")
                ));
    }
//`jdbc.query(SQL, RowMapper)`：执行 SELECT，把结果转成 `List<Article>`
//第二个参数 `(rs, rowNum) -> ...` 叫 **RowMapper（行映射器）**是lambda表达式：数据库查出来的每一 "行" 怎么变成一个 Java 对象，由这个 lambda 决定

    // 插入一篇新文章
    public void save(Article article) {
        jdbc.update("INSERT INTO article (title, content) VALUES (?, ?)",
                article.getTitle(), article.getContent());//预编译
    }
}
//预编译适用于sql里带值的地方，where的值，values的值
// 什么时候不能用预编译：
//（`SELECT * FROM ?`）表名 / 列名这类 "结构位置"是 SQL 的结构，不是值，`?` 只代表值
//ORDER BY 的排序字段也是列名
//（列名不能占位）
//此时可以用白名单校验

//JdbcTemplate是 Spring 封装好的 JDBC （java数据库连接）工具：**帮你管理数据库连接、执行 SQL、把结果转成对象**。你不需要关心 "怎么连数据库、怎么关连接" 这些脏活，只写 SQL 就行。