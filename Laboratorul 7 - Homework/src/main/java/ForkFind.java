import java.util.Hashtable;
import java.util.concurrent.RecursiveAction;

public class ForkFind extends RecursiveAction {
    private final Hashtable<String, String> dict;
    private final int start, length;
    private final String target;

    public ForkFind(Hashtable<String, String> dict, int start, int length, String target) {
        this.dict = dict;
        this.start = start;
        this.length = length;
        this.target = target;
    }
    protected void computeDirectly() {
        for (int i = start; i < start + length; i++) {
            if(i <= dict.size()) {
                String poz = String.valueOf(i);
                String word = dict.get(poz);
                if(word.indexOf(target) == 0){
                    System.out.println("Found a word which starts with " + target + " at : " + i);
                }
            }
        }
    }

    @Override
    protected void compute() {
        if (length < dict.size()) { computeDirectly(); return; }
        int split = length / 2;
        invokeAll(
                new ForkFind(dict, start, split, target),
                new ForkFind(dict, start + split, length - split, target)
        );
    }
}

