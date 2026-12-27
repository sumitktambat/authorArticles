package com.example.authorArticles.controller;


import com.example.authorArticles.service.AuthorArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/authorArticles")
public class AuthorArticleController {

    @Autowired
    private AuthorArticleService authorArticleService;
    @GetMapping("/authorArticleList")
    public List<String> getAuthorHistory(@RequestParam String authorName)
    {
        List <String> history = new ArrayList<>();
        history.addAll(authorArticleService.getAuthorArticles(authorName));
        return history;
    }
}
