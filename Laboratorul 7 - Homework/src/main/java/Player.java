
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class Player implements Runnable {
    private String name;
    private Game game;

    // thread
    public boolean running = true;
    public boolean available = false;

    public int points;

    // timer
    int secondsPassed = 0;
    Timer timer = new Timer();
    TimerTask task = new TimerTask() {
        public void run() {
            if (game.getPlayers().get(game.getPlayers().size() - 2).running) {

                ++secondsPassed;
                System.out.println("Seconds passed: " + secondsPassed);

                if (secondsPassed == 1) {
                    for(int index = 0; index < game.getPlayers().size() - 1; ++index) {
                        game.getPlayers().get(index).running = false;
                    }
                }
            } else {
                game.finalScore();
                timer.cancel();
            }
        }
    };

    public Player(String name) {
        this.name = name;
    }

    private boolean submitWord() throws InterruptedException {
        List<Tile> extracted = game.getBag().extractTiles(7);

        if (extracted.isEmpty()) {
            return false;
        }
        else {
            String word = new String();
            int wordPoints = 0;

            for(Tile letter : extracted){
                word = word + letter.getLetter();
                wordPoints = wordPoints + letter.getPoints();
            }

            this.points = this.points + (wordPoints * word.length());
            this.game.getBoard().addWord(this, word);

            int position = 0;
            for(Player player : game.getPlayers()) {
                if (player.getName().equals(this.name)) {
                    if (position + 1 <= game.getPlayers().size() - 2) {
                        ++position;
                        game.getPlayers().get(position).available = true;
                    } else {
                        game.getPlayers().get(0).available = true;
                    }
                }
                position++;
            }

            return true;
        }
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

    //getters
    public String getName() {
        return this.name;
    }
    public Game getGame() {
        return this.game;
    }
    public boolean isRunning() {
        return this.running;
    }

    public synchronized void run() {
        if (Thread.currentThread().isDaemon()) {
            this.timer.scheduleAtFixedRate(this.task, 1000, 1000);
        }
        else {
            while(running) {
                try {
                    while(!available) {
                        try {
                            wait(150);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }

                    if (!submitWord()) {
                        running = false;
                    }

                    available = false;
                    notifyAll();

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        }
    }
}
