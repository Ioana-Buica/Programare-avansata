package com.company;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        long startTime = System.nanoTime();

        // citim n si p - ( n, p be two integers )
        Scanner INT = new Scanner( System.in );
        System.out.print( "Enter the value for p: " );
        int p = INT.nextInt();

        System.out.print( "Enter the value for n: " );
        int n = INT.nextInt();

        int m = -1; // nr de litere din alfabet

        // citim literele
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the letters: ");
        // citeste litere
        String input = scanner.nextLine();
        // salveaza literele in st
        String st = new String();
        // se opreste cand am scris stop
        while(! input.equals("stop")) {
            // folosim un simbol pt a separa literele
            int length = input.length();  //Calling the inbuilt lenght() method
            // adaugam input daca este litere + daca nu a mai fost adaugat
            if ( length <= 1 && !st.contains(input) && input.matches("[a-zA-Z]+"))
            {
                st += input + ",";
                // calculam cate litere are alfabetul format de noi
                m ++;
            }
            // citim urmatoarea linie
            input = scanner.nextLine();
        }
        // C1,...,Cm a set of letters (the alphabet)
        // splitting the string to have its content in an array
        String[] litere = st.split(",");

        // Create an array of n strings (called words)
        ArrayList<String> words = new ArrayList<>(n);

        for(int i = 0; i < n; i++ )
        {
            // unde salvam cuvantul format
            String cuv = new String();
            // each word containing exactly p characters from the given alphabet.
            int nr = 0;
            while(nr < p) {
                nr ++;
                // alege un numar intre 0 si m+1
                int rand = (int)(Math.random() * ( m + 1 ) ) ;
                // adaugam litere in cuvant
                cuv = cuv + litere[rand];
            }
            // punem cuvantul format in array
            words.add(i,cuv);
        }
        // Display on the screen the generated array.
        System.out.println(words);

        // Create a boolean n x n matrix, representing the adjacency relation of the words.
        boolean[][] matrix = new boolean[n][n];

        for(int i = 0; i < n; i++ )
            for(int j = i + 1; j < n; j++)
            {
                int ok = 0;
                matrix[i][i] = true ;
                // Two words are neighbors if they have a common letter.
                for(int l = 0; l < p && ok != 1; l++)
                    for(int w = 0; w < p; w++)
                    {
                        if(Character.compare(words.get(i).charAt(l),words.get(j).charAt(w)) == 0) {
                            matrix[i][j] = true ;
                            matrix[j][i] = true ;
                            ok = 1;
                        }
                    }
            }

        ArrayList<String>[] neighbors = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            neighbors[i] = new ArrayList<String>();
            for(int j = 0; j < n; j++) {
                if(matrix[i][j] == true && j != i)
                neighbors[i].add(words.get(j));
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < neighbors[i].size(); j++) {
                System.out.print(neighbors[i].get(j) + " ");
            }
            System.out.println();
        }

        long endTime = System.nanoTime();

        // get the difference between the two nano time valuess
        long timeElapsed = endTime - startTime;

        System.out.println("Execution time in nanoseconds: " + timeElapsed);
    }
}
