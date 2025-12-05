package com.chamath.news_website.dto;

import lombok.Data;

import java.util.List;

@Data
public class NewsRequestDTO {
    String headline;
    String content;
    List<String> categories;
}
