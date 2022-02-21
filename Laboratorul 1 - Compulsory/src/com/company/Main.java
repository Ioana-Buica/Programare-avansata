package com.company;

public class Main {

    static int SumOfDigits (int number)
    {
        int result = 10;
        while( result > 9 )
        {
            result = 0;
            while( number > 10)
            {
                int c = number % 10;
                result = result + c;
                number = number / 10;
            }
            result = result + number;
            number = result;
        }
        return result;
    }
    public static void main(String[] args)
    {
        // Display on the screen the message "Hello World!".
        System.out.println("Hello World");

        // Define an array of strings languages, containing {"C", "C++", "C#", "Python", "Go", "Rust", "JavaScript", "PHP", "Swift", "Java"}
        String[] languages = {"C", "C++", "C#", "Python", "Go", "Rust", "JavaScript", "PHP", "Swift", "Java"};

        // Generate a random integer n: int n = (int) (Math.random() * 1_000_000);
        int n = (int) (Math.random() * 1_000_000);

        // Compute the result obtained after performing the following calculations:
        // multiply n by 3
        n = n * 3;

        // add the binary number 10101 to the result
        int r = Integer.parseInt("10101",2);

        // add the hexadecimal number FF to the result;
        r = r + Integer.parseInt("FF",16);

        //  multiply the result by 6
        r = r * 6;

        // Compute the sum of the digits in the result obtained in the previous step.
        // This is the new result. While the new result has more than one digit,
        // continue to sum the digits of the result.
        int result = SumOfDigits(r);

        // Display on the screen the message: "Willy-nilly, this semester I will learn " + languages[result].
        System.out.println( "Willy-nilly, this semester I will learn " + languages[result] + ".");
    }
}
