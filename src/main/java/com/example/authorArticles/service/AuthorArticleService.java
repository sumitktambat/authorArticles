package com.example.authorArticles.service;


import com.example.authorArticles.dto.ArticleDTO;
import com.example.authorArticles.dto.ArticleDataDTO;
import com.example.authorArticles.dto.AuthorDTO;
import com.example.authorArticles.dto.AuthorDataDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriUtils;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AuthorArticleService {

    @Autowired
    private AuthorDTO authorDTO;

    @Autowired
    private ArticleDTO articleDTO;

    @Autowired
    private WebClient webClient;


    public List<String> getAuthorArticles(String author)
    {
        List <String> authorArticles = new ArrayList<>();

        authorArticles.addAll(getAuthorDetails(author));
        authorArticles.addAll(getArticleList(author));
        return authorArticles;
    }

    public List<String> getAuthorDetails(String author)
    {
        List <String> aboutList = new ArrayList<>();
        String url = "https://jsonmock.hackerrank.com/api/article_users?username=";
        String encodedAuthor = UriUtils.encode(author, "UTF-8");
        String fullUrl = url + encodedAuthor;

        Mono<AuthorDTO> authorResponse = webClient.get().uri(fullUrl).retrieve().bodyToMono(AuthorDTO.class);

        authorDTO = authorResponse.block();
        if(authorDTO != null)
        {
            for (AuthorDataDTO authorDataDTO : authorDTO.getData())
            {
                if (authorDataDTO.getAbout() != null && !authorDataDTO.getAbout().isEmpty())
                {
                    aboutList.add(authorDataDTO.getAbout());
                }
            }
        }

        return aboutList;
    }

    public List<String> getArticleList(String author)
    {
        List <String> articleList = new ArrayList<>();
        String url = "https://jsonmock.hackerrank.com/api/articles?author=";
        String encodedAuthor = UriUtils.encode(author, "UTF-8");

        int totalPages = 1;

        for (int page = 1; page <= totalPages; page++) {
            String fullUrl = url + encodedAuthor + "&page=" + page;
            Mono<ArticleDTO> authorResponse = webClient.get().uri(fullUrl).retrieve().bodyToMono(ArticleDTO.class);
            articleDTO = authorResponse.block();
            if (articleDTO != null) {
                totalPages = articleDTO.getTotalPages();
                for (ArticleDataDTO articleDataDTO : articleDTO.getData()) {
                    if (articleDataDTO.getTitle() != null && !articleDataDTO.getTitle().isEmpty()) {
                        articleList.add(articleDataDTO.getTitle());
                    } else if (articleDataDTO.getStoryTitle() != null && !articleDataDTO.getStoryTitle().isEmpty()) {
                        articleList.add(articleDataDTO.getStoryTitle());
                    }
                }
            }
        }

        return articleList;
    }
}
