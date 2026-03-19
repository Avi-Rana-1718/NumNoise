package com.avirana.utils;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Objects;

public class NoiseLoader {
    public static HashMap<Integer, Clip> load() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        HashMap<Integer, Clip> soundMapper = new HashMap<>();
        String[] audioFiles = {"bonjour.wav", "ey.wav", "hey.wav", "hey2.wav", "hey3.wav", "a.wav"};

        for(int i=0;i<audioFiles.length;i++) {
            Integer key = i+1;
            InputStream inputStream = NoiseLoader.class.getResourceAsStream("/audio/" + audioFiles[i]);

            if(Objects.isNull(inputStream)) throw new Error("File not found: " + audioFiles[i]);

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(inputStream);
            AudioFormat audioFormat = audioStream.getFormat();
            AudioFormat targetStream = new AudioFormat(
                    AudioFormat.Encoding.PCM_SIGNED,
                    audioFormat.getSampleRate(),
                    16,
                    audioFormat.getChannels(),
                    audioFormat.getChannels()*2,
                    audioFormat.getSampleRate(),
                    false
            );

            AudioInputStream convertedStream = AudioSystem.getAudioInputStream(targetStream, audioStream);


            Clip clip = AudioSystem.getClip();
            clip.open(convertedStream);
            System.out.println(key);
            soundMapper.put(key, clip);
        }

        return soundMapper;
    }


}
