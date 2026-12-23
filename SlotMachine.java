import java.util.Scanner;
import java.util.Random;


public class SlotMachine {

    public static void main(String [] args){
        Scanner scanner = new scanner(System.in);
        int balance = 100;
        int payout;
        int bet ;
        String[] row;
        System.out.println("************************************");
        System.out.println("Welcome to the slot machine game!!!");
        System.out.println("Symbol : 🍉  🎲  🔹  🎶  🎂 ");
        System.out.println("************************************/n");

        System.out.println("Enter the amount you want to bet :");
        bet =  scanner.nextInt();

if(bet >0 && bet <= balance){

    balance -= bet;

    System.out.println("Your placed bet is "+bet+"/n Your new balance is "+balance);
}else{
    System.out.println("The limit of bet cannot be lowen than 0 and higher than your balance");
    continue;
}

        System.out.println("The slot machine is spinning");
row = spinRow();
printRow(row);
    }

    static String[] spinRow {

String[] symbols = {"🍉" , "🎲" , "🔹" ," 🎶" , "🎂"};
String[] row = new String[3];


Random random = new Random();


for(int i=0;i<3;i++){

    row [i] = symbols[random.nextInt(symbols.length)];



}


return row;
    }


    static void printRow(String[] row){

    }

}
