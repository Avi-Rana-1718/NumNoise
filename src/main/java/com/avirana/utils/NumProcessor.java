package com.avirana.utils;

import javax.sound.sampled.Clip;
import java.util.HashMap;

public class NumProcessor {
    HashMap<Integer, Clip> soundMapper;

    public NumProcessor(HashMap<Integer, Clip> soundMapper) {
        this.soundMapper = soundMapper;
    }

    public void processInput(String input) throws Exception {
        int length = input.length();

        for(int i=0;i<length;i++) {
            int key = input.charAt(i) - '0';
            processKey(key);
        }
    }

    private void processKey(Integer key) throws Exception {

        System.out.println(key);

        if(key==0) {
           Thread.sleep(500);
            return;
        }

        if(!soundMapper.containsKey(key)) {
            throw new Exception("Invalid key provided: No sound mapped with provided key!");
        }


        Clip clip = soundMapper.get(key);
        clip.setFramePosition(0);
        clip.start();
        Thread.sleep(clip.getMicrosecondLength()/1000);
        clip.stop();
        System.out.println("Playing note: " + key);
    }
}
