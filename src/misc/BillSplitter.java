package misc;

import java.util.Scanner;

/*
 * Restaurant Bill Splitter
 * Reads the bill, the number of people and a service rating (1-5).
 * Bills over 5000 get a 5% discount. The tip depends on the rating:
 * 1 = 0%, 2 = 5%, 3 = 10%, 4 = 15%, 5 = 20% (of the discounted bill).
 * The total is then split equally between everyone.
 *
 * Input : bill 6000, people 4, rating 4
 * Output: Discount : 300.00 | Tips : 855.00 | total : 6555.00 | each of 4 people pays 1638.75
 */
public class BillSplitter {
    static void main(String[] args) {
      // restuarant bill splitter

        Scanner in = new Scanner(System.in);
        double bill;
        int number_of_people;
        int rating;
        double discount=0;
        double tips=0;

        System.out.printf("Enter the billing amount :");
        bill = in.nextDouble();

        System.out.printf("enter the number of people :");
        number_of_people = in.nextInt();
        System.out.printf("enter the rating :");
        rating = in.nextInt();
        if (bill <= 0 || number_of_people <= 0 || rating < 1 || rating > 5) {
            System.out.println("Invalid input. Bill and people must be positive, rating 1-5.");
            in.close();
            return;
        }

        if(bill>5000){
            discount = bill*0.05 ;

        }
        double subtoal = bill-discount;

       if(rating==1){
           tips = subtoal*0;

       } else if (rating==2) {
           tips =  subtoal*0.05;
       }
       else if (rating==3) {
           tips =  subtoal * 0.10;
       }
       else if (rating==4) {
           tips =  subtoal * 0.15;
       }
       else if (rating==5) {
           tips =  subtoal * 0.20;
       }


      double total_amount = (bill - discount )+ tips;
        double split = total_amount / number_of_people;
        String word = (number_of_people==1) ? "person" : "people";

        System.out.printf("Discount : %.2f |  Tips : %.2f | total : %.2f  | each of %d %s pays %.2f",discount,tips,total_amount,number_of_people,word,split);

        in.close();
    }
    }

