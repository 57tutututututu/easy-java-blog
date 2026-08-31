package com.myblog.blog.repository;

import com.myblog.blog.model.Article;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ArticleRepository {

    private List<Article> articles = new ArrayList<>();

    public ArticleRepository() {
        articles.add(new Article("我的第一篇博客", "今天开始学Java和安全"));
        articles.add(new Article("安全学习笔记", "SQL注入很危险，后面会亲手演示"));
        articles.add(new Article("MVC与IoC", "用博客项目理解Spring核心思想"));
    }

    public List<Article> findAll() {
        return articles;
    }
    public void save(Article article) {
        articles.add(article);   // 把新文章加进列表（现在是内存，重启就没了）
    }

}
