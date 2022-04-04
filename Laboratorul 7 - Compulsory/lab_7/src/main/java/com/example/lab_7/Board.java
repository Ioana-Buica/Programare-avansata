package com.example.lab_7;

import java.util.ArrayList;
import java.util.Collection;

public class Board {
    private final Collection<String> words = new ArrayList(); //a collection for words;

    // ?????????
    public void addWord(Player player, String word) {
        //add the word to the collection;
        words.add(word);
        System.out.println(player.getName() + ": " + word);
    }
    @Override
    public String toString() {
        return words.toString();
    }
}
