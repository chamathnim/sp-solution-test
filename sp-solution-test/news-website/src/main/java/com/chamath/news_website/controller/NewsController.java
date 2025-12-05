package com.chamath.news_website.controller;

import com.chamath.news_website.dto.NewsRequestDTO;
import com.chamath.news_website.model.News;
import com.chamath.news_website.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news")
public class NewsController {

    @Autowired
    public NewsService newsService;

    @PostMapping("add")
    public ResponseEntity<News> addNews(@RequestBody News news){
        return ResponseEntity.ok(newsService.addNews(news));
    }

    @GetMapping("/category")
    public ResponseEntity<List<String>> getHeadlinesByCategory(@RequestBody NewsRequestDTO newsRequestDTO){
        return ResponseEntity.ok(newsService.getHeadlinesByCategory(newsRequestDTO.getCategories().get(0)));
    }

    @GetMapping("getNews")
    public ResponseEntity<News> getNews(@RequestBody NewsRequestDTO newsRequestDTO){
        return ResponseEntity.ok(newsService.getNews(newsRequestDTO.getHeadline()));
    }

    @GetMapping("getAllNews")
    public ResponseEntity<List<News>> getAllNews(){
        return ResponseEntity.ok(newsService.getAllNews());
    }
}
