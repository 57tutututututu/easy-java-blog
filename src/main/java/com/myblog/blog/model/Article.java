package com.myblog.blog.model;

public class Article {
    private  final String title;    // 标题
    private final String content;  // 内容
//`final` 是 Java 的一个关键字，意思就一个字：**"定了，不许改"**。用在变量上时，这个变量**只能被赋值一次**，之后再赋值就报错
    public Article(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // getter：别人想读我的私有字段，只能通过这两个"窗口"
    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
