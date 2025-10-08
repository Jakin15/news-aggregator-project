package com.newsaggregator.controller;

import com.newsaggregator.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NewsController {

    @Autowired
    private NewsService newsService;

    @GetMapping("/") // This maps the root URL (e.g., http://localhost:8080) to this method
    public String home(Model model) {
        // Get all articles from the service and add them to the model
        // so the HTML template can access them.
        model.addAttribute("articles", newsService.getAllArticles());
        return "index"; // This tells Spring to render the "index.html" template
    }
}
