package com.newsaggregator.service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.newsaggregator.model.Article;
import com.newsaggregator.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.InputStreamReader;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

@Service
public class NewsService {

    @Autowired
    private ArticleRepository articleRepository;

    // This will read the API key from application.properties
    @Value("${newsapi.key}")
    private String apiKey;

    // Fetches news automatically every hour.
    // initialDelay waits 5 seconds before the first run.
    @Scheduled(initialDelay = 5000, fixedRate = 3600000)
    public void fetchAndSaveNews() {
        System.out.println("Fetching latest news...");
        try {
            String apiUrl = "https://newsapi.org/v2/top-headlines?country=us&apiKey=" + apiKey;
            URL url = new URL(apiUrl);
            InputStreamReader reader = new InputStreamReader(url.openStream());

            JsonObject jsonObject = new Gson().fromJson(reader, JsonObject.class);
            Article[] articles = new Gson().fromJson(jsonObject.get("articles"), Article[].class);

            for (Article article : articles) {
                // Check if article with the same URL already exists
                if (article.getUrl() != null && articleRepository.findByUrl(article.getUrl()).isEmpty()) {
                    articleRepository.save(article);
                    System.out.println("Saved new article: " + article.getTitle());
                }
            }
            System.out.println("News fetch complete.");

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error fetching or saving news.");
        }
    }

    public List<Article> getAllArticles() {
        // Fetch all articles from the database, sorted by published date
        return articleRepository.findAll();
    }
}
