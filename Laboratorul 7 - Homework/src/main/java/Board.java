
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Board {
    private final Collection<String> words = Collections.synchronizedCollection(new ArrayList());

    public Board() {
    }

    public synchronized void addWord(Player player, String word) {
        this.words.add(word);
        PrintStream var10000 = System.out;
        String var10001 = player.getName();
        var10000.println(var10001 + ": " + word);
    }

    public String toString() {
        return this.words.toString();
    }
}
