
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class Player implements Runnable {
    private String name;
    private Game game;
    public boolean running = true;
    public int points;
    public boolean available = false;
    int secondsPassed = 0;
    Timer timer = new Timer();
    TimerTask task = new TimerTask() {
        public void run() {
            if ((Player.this.game.getPlayers().get(Player.this.game.getPlayers().size() - 2)).running) {
                ++Player.this.secondsPassed;
                System.out.println("Seconds passed: " + Player.this.secondsPassed);
                if (Player.this.secondsPassed == 10) {
                    for(int index = 0; index < Player.this.game.getPlayers().size() - 1; ++index) {
                        Player.this.game.getPlayers().get(index).running = false;
                    }
                }
            } else {
                Player.this.game.finalScore();
                Player.this.timer.cancel();
            }

        }
    };

    public Player(String name) {
        this.name = name;
    }

    private boolean submitWord() throws InterruptedException {
        List<Tile> extracted = this.game.getBag().extractTiles(7);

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

            for(Iterator var7 = this.game.getPlayers().iterator(); var7.hasNext(); ++position) {
                Player player = (Player)var7.next();
                if (player.getName().equals(this.name)) {
                    if (position + 1 <= this.game.getPlayers().size() - 2) {
                        ++position;
                        this.game.getPlayers().get(position).available = true;
                    } else {
                        this.game.getPlayers().get(0).available = true;
                    }
                }
            }

            return true;
        }
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public void setName(String name) {
        this.name = name;
    }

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
            this.timer.scheduleAtFixedRate(this.task, 1000L, 1000L);
        } else {
            while(this.running) {
                try {
                    while(!this.available) {
                        try {
                            this.wait(150L);
                        } catch (InterruptedException var2) {
                            var2.printStackTrace();
                        }
                    }

                    if (!this.submitWord()) {
                        this.running = false;
                    }

                    this.available = false;
                    this.notifyAll();
                } catch (InterruptedException var3) {
                    var3.printStackTrace();
                }
            }

        }
    }
}
