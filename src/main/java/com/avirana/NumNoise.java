package com.avirana;


import com.avirana.utils.NoiseLoader;
import com.avirana.utils.NumProcessor;

import javax.sound.sampled.Clip;
import java.util.HashMap;
import java.util.Scanner;

public class NumNoise {
    public static void main(String[] args) throws Exception {
        HashMap<Integer, Clip> noiseMapper = NoiseLoader.load();
        NumProcessor numProcessor = new NumProcessor(noiseMapper);
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        while(!input.equals("exit")) {
            numProcessor.processInput(input);
            input = scanner.nextLine();
        }
    }
}