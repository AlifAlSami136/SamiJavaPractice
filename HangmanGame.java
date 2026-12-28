/*
 Layout
 -Word in a txt file
 -wordDash in a ArrayList
 -Dashes in a loop to remove brackets and the commas
 -
 */

import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class HangmanGame {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int wrongGuesses = 0;

        String word = "pizza";
 char guess;

        ArrayList<Character> wordDash = new ArrayList<>();


        for (int i = 0; i < word.length(); i++) {
            wordDash.add('_');
        }

        System.out.println(wordDash);
        System.out.println("************************************");
        System.out.println("  WELCOME TO JAVA HANGMAN GAME !!!!! ");
        System.out.println("************************************");
 

while(wrongGuesses < 6){

     String getHangmanArt = getHangmanArt(wrongGuesses);
System.out.println(getHangmanArt);
        System.out.print("Word:");

        for (Character c : wordDash) {

            System.out.print(c + " ");
        }

        System.out.println("Please enter your guess: ");
        guess = scanner.next().toUpperCase().charAt(0);

        if(word.indexOf(guess) >= 0){

            for(int i = 0; i < word.length(); i++){

                if(word.charAt(i) == guess){
                    wordDash.set(i, guess);
                }
            }
if(!wordDash.contains("_")){
    System.out.println(getHangmanArt(wrongGuesses));
    System.out.println("You Win ");
    System.out.println("Game over");
    System.out.println("The word was : " + word);
    break;
}
            System.out.println("Correct guess!");
         
        }else{
            System.out.println("Wrong guess!");
        }

       

        }



        if (wrongGuesses <= 6){
            System.out.println(getHangmanArt(wrongGuesses));
        System.out.println("Game Over");
        System.out.println("The word was:" + word);
        }

//        System.out.println(getHangmanArt);

    }

    static String getHangmanArt(int wrongGuesses) {


        return switch (wrongGuesses) {
            case 0 -> """
                    
                    
                    
                    """;
            case 1 -> """
                     O 
                    
                    
                    """;
            case 2 -> """
                      O
                       \
                    
                    """;
            case 3 -> """
                      O
                     / \\
                    
                    """;
            case 4 -> """
                      O          
                     / \\
                     /  
                    """;
            case 5 -> """
                     O          
                    / \\
                    / \\ 
                    
                    
                    """;
            case 6 -> """
                      O          
                     /|\\
                     / \\ 
                    
                    """;


            default -> "Invalid Guess!";

        };
    }


}
