package dictionary;

import java.util.Hashtable;

public abstract class Dictionary {

    public Hashtable<String, String> my_dict = new Hashtable<String, String>();

    public boolean isWord(String str) {
        int i = 1;
        String poz = String.valueOf(i);
        while (i <= my_dict.size()) {
            if (my_dict.get(poz).equals(str)) {
                return true;
            }
            i++;
            poz=String.valueOf(i);
        }
        return false;
    }

    public void wordStartsWithLetter(String prefix){
        int i = 1;
        String poz = String.valueOf(i);
        String word = new String();
        while (i <= my_dict.size()) {
            word = my_dict.get(poz);
            if(word.indexOf(prefix) == 0){
                System.out.println(word);
            }
            i++;
            poz = String.valueOf(i);
        }
    }

    public void addWord(String word){
        String poz = String.valueOf(my_dict.size()+1);
        my_dict.put(poz, word);
    }

    public void removeWord(String poz){
        my_dict.remove(poz);
    }
}
