package com.interview.year2026.oopsdesign.prototype;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        List<String> weapons = new ArrayList<>();
        weapons.add("Rifle");

        GameBotCharacter gbc = new GameBotCharacter("ABC", 10, 99,
                weapons);
        System.out.println("GameBot :: "+ gbc.toString());
        long endTime = System.currentTimeMillis();
        System.out.println("Total Time in Object Creation(gbc):: " + (endTime-startTime));

        startTime = System.currentTimeMillis();
        GameBotCharacter gbc1 = gbc.customizedClone();
        gbc1.setName("XYZ");
        System.out.println("GameBot :: "+ gbc1.toString());
        endTime = System.currentTimeMillis();
        System.out.println("Total Time in Object Creation (gbc1):: " + (endTime-startTime));

        startTime = System.currentTimeMillis();
        GameBotCharacter gbc2 = gbc.customizedClone();
        gbc2.setName("MNO");
        List<String> weapons1 = gbc1.getWeapons();
        weapons1.add("Gun");
        System.out.println("GameBot :: "+ gbc2.toString());
        endTime = System.currentTimeMillis();
        System.out.println("Total Time in Object Creation (gbc2):: " + (endTime-startTime));

        // -------------------------
        System.out.println(gbc);
        System.out.println(gbc1);
        System.out.println(gbc2);


    }
}
