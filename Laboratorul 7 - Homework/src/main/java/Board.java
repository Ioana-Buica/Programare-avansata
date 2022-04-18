
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Board {
    private final Collection<String> words = Collections.synchronizedCollection(new ArrayList());

    public Board() {
    }

    public synchronized void addWord(Player player, String word) {
        this.words.add(word);
        System.out.println(player.getName() + " : " + word);
    }

    public String toString() {
        return this.words.toString();
    }
}
