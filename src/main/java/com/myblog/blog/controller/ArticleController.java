package com.myblog.blog.controller;

import com.myblog.blog.model.Article;
import com.myblog.blog.repository.ArticleRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ArticleController {

    private final ArticleRepository repository;

    public ArticleController(ArticleRepository repository) {
        this.repository = repository;
    }

    // 文章列表页（GET /articles）——原来的
    @GetMapping("/articles")
    public String list(Model model) {
        List<Article> articles = repository.findAll();
        model.addAttribute("articles", articles);
        return "article-list";
    }

    // 发表文章的表单页（GET /articles/new）——新增
    @GetMapping("/articles/new")
    public String newArticle() {
        return "article-new";
    }

    // 处理表单提交（POST /articles）——新增
    @PostMapping("/articles")
    public String createArticle(@RequestParam String title,
                                @RequestParam String content) {
        repository.save(new Article(title, content));
        return "redirect:/articles";   // 保存完，跳回列表页
    }
}
