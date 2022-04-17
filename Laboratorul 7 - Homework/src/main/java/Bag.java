import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Bag {
    private final Collection<Tile> letters = Collections.synchronizedCollection(new ArrayList());

    public Bag() {
        for(char c = 'a'; c < 'z'; ++c) {
            byte number;
            Tile letter;
            int index;
            if (c == 'a') {
                number = 9;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'b') {
                number = 2;
                letter = new Tile(c, 3);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'c') {
                number = 2;
                letter = new Tile(c, 3);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'd') {
                number = 4;
                letter = new Tile(c, 2);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'e') {
                number = 12;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'f') {
                number = 2;
                letter = new Tile(c, 4);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'g') {
                number = 3;
                letter = new Tile(c, 2);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'h') {
                number = 2;
                letter = new Tile(c, 4);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'i') {
                number = 9;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'j') {
                number = 1;
                letter = new Tile(c, 8);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'k') {
                number = 1;
                letter = new Tile(c, 5);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'l') {
                number = 4;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'm') {
                number = 2;
                letter = new Tile(c, 3);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'n') {
                number = 6;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'o') {
                number = 8;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'p') {
                number = 2;
                letter = new Tile(c, 3);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'q') {
                number = 1;
                letter = new Tile(c, 10);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'r') {
                number = 6;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 's') {
                number = 4;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 't') {
                number = 6;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'u') {
                number = 4;
                letter = new Tile(c, 1);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'v') {
                number = 2;
                letter = new Tile(c, 4);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'w') {
                number = 2;
                letter = new Tile(c, 4);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'x') {
                number = 1;
                letter = new Tile(c, 8);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'y') {
                number = 2;
                letter = new Tile(c, 4);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }

            if (c == 'z') {
                number = 1;
                letter = new Tile(c, 10);

                for(index = 0; index < number; ++index) {
                    this.letters.add(letter);
                }
            }
        }

    }

    public synchronized List<Tile> extractTiles(int howMany) {
        List<Tile> extracted = new ArrayList();

        for(int i = 0; i < howMany && !this.letters.isEmpty(); ++i) {
            extracted.add(this.letters.iterator().next());
            this.letters.remove(this.letters.iterator().next());
        }

        return extracted;
    }

    public Collection<Tile> getLetters() {
        return this.letters;
    }
}
