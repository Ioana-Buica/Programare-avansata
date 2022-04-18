
import dictionary.Dictionary;
import dictionary.MockDictionary;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;

public class Game {
    private final Bag bag = new Bag();
    private final Board board = new Board();
    private final Dictionary dictionary = new MockDictionary();
    private final List<Player> players = new ArrayList();

    public Game() {
    }

    public void addPlayer(Player player) {
        this.players.add(player);
        player.setGame(this);
    }

    public void play() {
        for(Player player : players) {
            Thread t = new Thread(player);
            if (player.getName().equals("Timer")) {
                t.setDaemon(true);
            }
            t.start();
        }

    }

    public void finalScore() {
        for(Player player : players) {
            if (!player.getName().equals("Timer")) {
                System.out.println(player.getName() + " : " + player.points);
            }
        }
    }

    public static void main(String[] args) {
        Game game = new Game();

        game.addPlayer(new Player("Player 1"));
        game.addPlayer(new Player("Player 2"));
        game.addPlayer(new Player("Player 3"));
        game.addPlayer(new Player("Timer"));

        game.play();
        game.getPlayers().get(0).available = true;

        String word = "qwe";

        if(!game.dictionary.isWord(word)){
            System.out.println("The word '" + word + "' wasn't found in dictionary.");
        }
        word = "true";
        if(game.getDictionary().isWord(word)){
            System.out.println("The word '" + word + "' was found in dictionary.\n");
        }

         game.dictionary.wordStartsWithLetter("ab");
         System.out.println("\n");

         ForkFind findWord = new ForkFind(game.dictionary.my_dict,1,game.getDictionary().my_dict.size(),"ab");
         ForkJoinPool pool = new ForkJoinPool();
         pool.invoke(findWord);
         System.out.println("\n");

         game.dictionary.addWord("new");
         System.out.println(
                game.dictionary.my_dict.get(
                        String.valueOf(game.dictionary.my_dict.size())
                ));
         System.out.println("\n");

         game.dictionary.removeWord( String.valueOf(game.dictionary.my_dict.size()));
         System.out.println(
                game.dictionary.my_dict.get(
                        String.valueOf(game.dictionary.my_dict.size()+1)
                ));
         System.out.println("\n");
    }

    // getters
    public Bag getBag() {
        return this.bag;
    }
    public Board getBoard() {
        return this.board;
    }
    public List<Player> getPlayers() {
        return this.players;
    }
    public Dictionary getDictionary() {
        return dictionary;
    }
}
