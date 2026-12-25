//🍉  🎲  🔹  🎶  🎂 these are our symbols for slot machine

import java.util.Scanner;
import java.util.Random;

public class SlotMachine {

    static void main(String[] args) {

// JAVA SLOT MACHINE

// DECLARE VARIABLES
// DISPLAY WELCOME MESSAGE
// PLAY IF BALANCE > 0
// ENTER BET AMOUNT
//     VERIFY IF BET > BALANCE
//     VERIFY IF BET > 0
//     SUBTRACT BET FROM BALANCE
// SPIN ROW
// PRINT ROW
// GET PAYOUT
// ASK TO PLAY AGAIN
// DISPLAY EXIT MESSAGE

        Scanner scanner = new Scanner(System.in);
        int balance = 100;
        int bet;
        int payout;

        String[] row;

        System.out.println("====================================");
        System.out.println("WELCOME TO THE JAVA SLOT MACHINE GAME!");
        System.out.println("🍉  🎲  🔹  🎶  🎂");
        System.out.println("====================================");
        while (balance > 0) {


            System.out.println("Please enter the amount you want to bet:");
            bet = scanner.nextInt();
scanner.close();
            if (bet > balance || bet < 0) {

                System.out.println("Invalid input. Your bet cannot be higher than your balance or lower than 0!!!");
                continue;
            } else {
                System.out.println("The amount of your bet is :" + bet);

                balance -= bet;

                System.out.println("Your current balance is   :" + balance);


            }

            System.out.println("Spinning !!!");
            System.out.println("Spinning !!!");
            System.out.println("Spinning !!!");

            row = spinRow();
            printRow(row);
            payout = getPayout(row, bet);
            if (payout > 0) {
                System.out.println("You won $" + payout);

                balance += payout;

            } else {
                System.out.println("Sorry you lost this round!");
            }

            System.out.println("Your Current Total Balance IS :" + balance);


        }


    }

    static String[] spinRow() {
        Random random = new Random();
        String[] symbols = {"🍉", "🎲", "🔹", "🎶", "🎂"};
        String[] row = new String[3];
        //System.out.println(symbols[random.nextInt(symbols.length)]);


        for (int i = 0; i < 3; i++) {

            row[i] = symbols[random.nextInt(symbols.length)];
        }
        return row;
    }

    static void printRow(String[] row) {
        System.out.println("*************************************");
        System.out.println(" " + String.join("|", row));
        System.out.println("*************************************");


    }

    static int getPayout(String[] row, int bet) {
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {

            return switch (row[0]) {

                case "🍉" -> bet * 3;
                case "🎲" -> bet * 4;
                case "🔹" -> bet * 5;
                case "🎶" -> bet * 10;
                case "🎂" -> bet * 20;
                default -> 0;


            };
        }

        if (row[0].equals(row[1]) || row[1].equals(row[2]) || row[2].equals(row[0])) {

            return switch (row[0]) {

                case "🍉" -> bet * 1;
                case "🎲" -> bet * 2;
                case "🔹" -> bet * 3;
                case "🎶" -> bet * 5;
                case "🎂" -> bet * 10;
                default -> 0;


            };
        }

        return 0;

    }
}
