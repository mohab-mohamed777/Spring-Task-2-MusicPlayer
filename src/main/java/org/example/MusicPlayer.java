package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MusicPlayer {

    @Autowired
    private SpeakerService speakerService;

    @Autowired
    private MediaService mediaService;

    public void play(String songName) {
        mediaService.loadSong(songName);
        speakerService.playSound();
        System.out.println("Enjoy your music!");
    }
}