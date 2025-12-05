package com.chamath.news_website.dto;

import java.util.List;
import java.util.UUID;

public class NewsResponseDTO {
    UUID id;
    String headline;
    String content;
    List<String> categories;
}
