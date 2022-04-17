package com.example.lab_7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Board {
    private final Collection<String> words = Collections.synchronizedCollection(new ArrayList<>()); //a collection for words;

    public void addWord(Player player, String word) {
        //add the word to the collection;
        synchronized(words) {
            words.add(word);
            System.out.println(player.getName() + ": " + word);
        }
    }
    @Override
    public String toString() {
        return words.toString();
    }
}
