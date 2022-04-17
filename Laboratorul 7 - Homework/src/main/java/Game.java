
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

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
        Thread t;
        for(Iterator var1 = this.players.iterator(); var1.hasNext(); t.start()) {
            Player player = (Player)var1.next();
            t = new Thread(player);
            if (player.getName().equals("Timer")) {
                t.setDaemon(true);
            }
        }

    }

    public void finalScore() {
        Iterator var1 = this.players.iterator();

        while(var1.hasNext()) {
            Player player = (Player)var1.next();
            if (!player.getName().equals("Timer")) {
                PrintStream var10000 = System.out;
                String var10001 = player.getName();
                var10000.println(var10001 + " : " + player.points);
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

        game.dictionary.wordStartsWithLetter("ab");
    }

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
