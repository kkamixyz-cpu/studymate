package com.example.studymate.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbc;

    public UserRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public int insert(String username, String password) {
        String sql = "INSERT INTO users(username, password) VALUES(?,?)";
        return jdbc.update(sql, username, password);
    }

    public boolean existsByUsername(String username) {
        String sql = "SELECT COUNT(*) From users WHERE username=?";
        Integer count = jdbc.queryForObject(sql, Integer.class, username);
        return count != null && count > 0;
    }

    public String findPasswordByUsername(String username) {
        String sql = "SELECT password FROM users WHERE username=?";
        return jdbc.queryForObject(sql, String.class, username);
    }
}
