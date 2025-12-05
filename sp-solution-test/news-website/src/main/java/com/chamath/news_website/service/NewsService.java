package com.chamath.news_website.service;

import com.chamath.news_website.model.News;
import com.chamath.news_website.repositroy.NewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NewsService {

    @Autowired
    public NewsRepository newsRepository;

    public News addNews(News news) {
        return newsRepository.save(news);
    }

    public List<String> getHeadlinesByCategory(String category) {
        List<News> newsList = newsRepository.findByCategoriesContaining(category);
        return newsList.stream().map(x -> x.getHeadline()).toList();
    }

    public News getNews(String headline) {
        return newsRepository.findByHeadline(headline);
    }

    public List<News> getAllNews() {
        return newsRepository.findAll();
    }
}
