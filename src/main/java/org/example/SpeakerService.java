package org.example;

import org.springframework.stereotype.Component;

@Component
public class SpeakerService {
    public void playSound() {
        System.out.println("Playing sound through speakers...");
    }
}