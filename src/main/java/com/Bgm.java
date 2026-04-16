package com;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Bgm {
    String artist;
    String title;

    public Bgm(String artist, String title) {
        this.artist = artist;
        this.title = title;
    }

}
