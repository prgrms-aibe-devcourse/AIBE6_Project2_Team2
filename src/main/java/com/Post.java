package com;

import java.time.LocalDateTime;

public class Post {
    int id;
    String title;
    String content;
    // 좋아요
    int likes;
    // 댓글
    Comment comment;
    // 작성 시간
    LocalDateTime writeAt;

    public Post(int id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.likes = 0;
        this.writeAt = LocalDateTime.now();
    }

    // Getter

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public int getLikes() {
        return likes;
    }

    public Comment getComment() {
        return comment;
    }

    public LocalDateTime getWriteAt() {
        return writeAt;
    }
    // Setter

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }

}
