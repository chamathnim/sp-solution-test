package com.chamath.news_website.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Entity
@Data
@Table(name = "News")
public class News{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false)
    private String headline;

    @Column(nullable = false)
    private String content;

    @ElementCollection
    @CollectionTable(
            name = "news_categories",
            joinColumns = @JoinColumn(name = "news_id")
    )
    @Column(name = "category")
    private List<String> categories;
}
