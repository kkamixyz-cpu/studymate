package com.example.studymate.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class PostRepository {

    private final JdbcTemplate jdbc;

    public PostRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(String username, String content) {
        String sql = "Insert into posts(username,content)values(?,?)";
        jdbc.update(sql, username, content);
    }

    public List<Map<String, Object>> findByUsername(String username) {
        String sql = "SELECT*from posts where username=?";
        return jdbc.queryForList(sql, username);
    }

    public int deleteByUsername(String username) {
        String sql = "delete content from posts where username=?";
        return jdbc.update(sql, username);
    }

    public int updateByUsername
}
