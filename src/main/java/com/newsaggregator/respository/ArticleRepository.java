package com.newsaggregator.repository;

import com.newsaggregator.model.Article;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArticleRepository extends MongoRepository<Article, String> {
    // Custom method to find an article by its URL to prevent duplicates
    Optional<Article> findByUrl(String url);
}
