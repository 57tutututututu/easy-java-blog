package com.myblog.blog.model;

public class Article {
    private final Long id;        // 数据库主键；null 表示还没存进数据库
    //Long是包装类，可以为null，long是基本类型纯数字，不能为null，这里使用Long，要不然就分不清id是0还是没有id
    //`int`/`Integer`、`double`/`Double` 都是同样的关系
    private final String title;
    private final String content;

    // 从数据库读出来时用（带 id）
    public Article(Long id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }

    // 新增文章时用（还没 id）
    public Article(String title, String content) {
        this(null, title, content);
        //构造方法重载 + 调用另一个构造方法
        //`this(...)` 在构造方法里 = **调用同一个类的另一个构造方法**
        //规则：`this(...)` 必须是构造方法的第一行。
    }

    public Long getId() {
        return id;
        //Thymeleaf 模板的${article.id}只会找getId，方法不能叫getid
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
