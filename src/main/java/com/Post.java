package com;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Post {
    private int id;
    private String title;
    private String content;
    // 좋아요
    private int likes;
    // 작성 시간
    private LocalDateTime writeAt;
    // 유저 정보..?
    private User user;

    public Post(int id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.likes = 0;
        this.writeAt = LocalDateTime.now();
    }



}
