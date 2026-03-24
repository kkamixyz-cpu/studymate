package com.example.studymate.service;

import com.example.studymate.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PostService {

    private final PostRepository repo;

    public PostService(PostRepository repo) {
        this.repo = repo;
    }

    public void create(String username, String content) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("CONTENT_REQUIRED");
        }
        repo.insert(username, content);
    }

    public List<Map<String, Object>> getMyPosts(String username) {
        return repo.findByUsername(username);
    }
}
