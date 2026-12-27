/*
 Layout
 -Word in a txt file
 -wordDash in a ArrayList
 -Dashes in a loop to remove brackets and the commas
 -









 */


import java.sql.SQLOutput;
import java.util.ArrayList;

public class HangmanGame {



    public static void main(String[] args){
int wrongGuesses = 0 ;

String word = "pizza";





    ArrayList<Character> wordDash = new ArrayList<>();


    for(int i = 0; i < word.length(); i++){
        wordDash.add('_');
    }

        System.out.println(wordDash);
    System.out.println("************************************");
    System.out.println("  WELCOME TO JAVA HANGMAN GAME !!!!! ");
    System.out.println("************************************");

        System.out.print("Word:");

        for(Character c : wordDash){

            System.out.print(c +" ");
        }


String getHangmanArt = getHangmanArt(wrongGuesses);

//        System.out.println(getHangmanArt);

    }

    static String getHangmanArt(int wrongGuesses){


return switch(wrongGuesses){
case 0-> """
          
          
          
          """;
case 1-> """
           O 
             
             
          """;
case 2 ->  """
            O
             \
          
          """;
case 3 ->  """
            O
           / \\
                    
          """;
case 4 ->  """
            O          
           / \\
           /  
          """;
case 5->  """
          O          
         / \\
         / \\ 
          
          
          """;
case 6-> """
          O          
         /|\\
         / \\ 
        
        """;




default -> "Invalid Guess!";

};
    }


}



