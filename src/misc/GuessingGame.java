package misc;

import java.util.Scanner;
import java.util.Random;
/*
 * Number Guessing Game (work in progress)
 * Picks a random number from 1 to 100 and tells you how close your guess is:
 * "very hot" (within 5), "warm" (within 15) or "cold".
 *
 * Input : a guess between 1 and 100
 * Output: a hint, e.g. very hot / warm / cold
 * Note: right now it reads only one guess and prints the hint 7 times;
 * asking for a new guess each try is still to be added.
 */
public class GuessingGame {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();

        int randomNumber = random.nextInt(1,101);

        System.out.printf("Enter your Guess and it should be between 1 -100 :");
        int guessNumber = in.nextInt();

        int tries = 7;

        // checking

            if (tries==0){
                System.out.printf("your tries are finished start again ");
                return;
            }

            if(guessNumber>100 || guessNumber<0) {
                System.out.printf("invalid guess !!");
                return;
            }

            while (tries!=0){
                if (randomNumber-guessNumber<=5){
                    System.out.printf("very hot ");
                    tries = tries-1;
                    continue;
                }

                else if (randomNumber- guessNumber<=15) {
                    System.out.printf("warm");
                    tries = tries-1;
                continue;
                }

                else {
                    System.out.printf("cold");
                    tries = tries-1;
                 continue;
                }



            }

    }

}
