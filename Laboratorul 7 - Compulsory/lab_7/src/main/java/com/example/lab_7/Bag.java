package com.example.lab_7;

import java.util.*;

import com.example.lab_7.Tile;

public class Bag {
    private final List<Tile> letters = Collections.synchronizedList(new ArrayList<>());// declare a collection for tiles;
    public Bag() {
        for (char c = 'a'; c < 'z'; c++) {
            Random random = new Random();
            int int_random = random.nextInt(10);
            if(int_random == 0) int_random = 1;

            Tile letter = new Tile(c,int_random);
            for (int index = 0; index < 10; index++) {
                letters.add(letter);
            }
        }
    }
    public synchronized List<Tile> extractTiles(int howMany) {
        List<Tile> extracted = new ArrayList<>();
        for (int i = 0; i < howMany; i++) {
            if (letters.isEmpty()) {
                break;
            }
            extracted.add(letters.iterator().next());
            letters.remove(letters.iterator().next());
        }
        return extracted;
    }

    public Collection<Tile> getLetters() {
        return letters;
    }
}