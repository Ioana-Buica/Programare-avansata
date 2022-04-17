package com.example.lab_7;

import java.util.List;

public class Player implements Runnable {
    private String name;
    private Game game;
    private boolean running = true;

    public Player(String name) { this.name = name; }
    private boolean submitWord() throws InterruptedException {
        List<Tile> extracted = game.getBag().extractTiles(7);
        if (extracted.isEmpty()) {
            return false;
        }
        String word = new String();
        //create a word with all the extracted tiles;
        for (Tile letter: extracted){
            word = word + letter.getLetter();
        }
        game.getBoard().addWord(this, word);
        Thread.sleep(50); //make the player sleep 50ms;
        return true;
    }
    // setters
    public void setGame(Game game) {
        this.game = game;
    }
    public void setRunning(boolean running) {
        this.running = running;
    }
    public void setName(String name) {
        this.name = name;
    }

    // getters
    public String getName() {
        return name;
    }
    public Game getGame() {
        return game;
    }
    public boolean isRunning() {
        return running;
    }

    //implement the run method;
    @Override
    public synchronized void run() {
        while (running) {
            try {
                if (!submitWord()) {
                    running = false;
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
