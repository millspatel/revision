package misc;

import java.util.Scanner;
import java.util.Random;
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
