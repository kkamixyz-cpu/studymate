CREATE TABLE posts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    content TEXT,
    created_at Timestamp default current_timestamp
);