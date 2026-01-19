package org.example;

import org.springframework.stereotype.Component;

@Component
public class MediaService {
    public void loadSong(String songName) {
        System.out.println("Loading song: " + songName);
    }
}