import java.util.Scanner;

public class NumberProblems {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int choice;

        do {
            System.out.println();
            System.out.println("===== Number Problems =====");
            System.out.println("1. Even or Odd");
            System.out.println("2. Largest of Three");
            System.out.println("3. Factorial");
            System.out.println("4. Sum of Digits");
            System.out.println("5. Reverse Number");
            System.out.println("6. Palindrome");
            System.out.println("7. Prime Number");
            System.out.println("8. Armstrong Number");
            System.out.println("9. Fibonacci Series");
            System.out.println("10. Perfect Number");
            System.out.println("11. Strong Number");
            System.out.println("12. Count Number");
            System.out.println("13. GCD / HCF");
            System.out.println("14. Odd Even Sum");
            System.out.println("0. Exit");
            System.out.printf("Enter your choice : ");
            choice = in.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.printf("Enter the number : ");
                    int number = in.nextInt();
                    oddEven(number);
                }
                case 2 -> {
                    System.out.printf("enter the value of a :");
                    int a = in.nextInt();
                    System.out.printf("enter the value of b :");
                    int b = in.nextInt();
                    System.out.printf("enter the value of c :");
                    int c = in.nextInt();
                    largestThreeNumber(a, b, c);
                }
                case 3 -> {
                    System.out.printf("Enter the number :");
                    int number = in.nextInt();
                    if (number < 0) {
                        System.out.printf("factorial is not defined for negative numbers ");
                    } else {
                        long factorial = factorialNumber(number);
                        System.out.printf("the factorial of %d is %d ", number, factorial);
                    }
                }
                case 4 -> {
                    System.out.printf("Enter the number : ");
                    int number = in.nextInt();
                    int result = sumOfDigits(number);
                    System.out.printf("the sum of digit of %d is %d", number, result);
                }
                case 5 -> {
                    System.out.printf("Enter the number : ");
                    long number = in.nextLong();
                    long result = reverseNumber(number);
                    System.out.printf("the reverse  of %d is %d", number, result);
                }
                case 6 -> {
                    System.out.printf("Enter the number : ");
                    long number = in.nextLong();
                    if (isPalindrome(number)) {
                        System.out.printf("%d is a palindrome number ", number);
                    } else {
                        System.out.printf("%d is not a palindrome number ", number);
                    }
                }
                case 7 -> {
                    System.out.printf("enter the number : ");
                    int number = in.nextInt();
                    if (isPrime(number)) {
                        System.out.printf("%d is  a prime number  ", number);
                    } else {
                        System.out.printf("%d is not a prime number ", number);
                    }
                }
                case 8 -> {
                    System.out.printf("Enter the number : ");
                    int number = in.nextInt();
                    if (isArmstrong(number)) {
                        System.out.printf("%d is an armstrong number ", number);
                    } else {
                        System.out.printf("%d is not an armstrong number ", number);
                    }
                }
                case 9 -> {
                    System.out.printf("Enter how many numbers : ");
                    int n = in.nextInt();
                    fibonacciSeries(n);
                }
                case 10 -> {
                    System.out.printf("Enter the number : ");
                    int number = in.nextInt();
                    if (perfectNumber(number)) {
                        System.out.printf("%d is a perfect number ", number);
                    } else {
                        System.out.printf("%d is not a perfect number ", number);
                    }
                }
                case 11 ->{
                    System.out.printf("Enter the Number :");
                    int number = in.nextInt();
                    if (isStrong(number)){
                        System.out.printf("%d is a Strong number ",number);
                    }
                    else System.out.printf("%d is not a strong number",number);
                }

                case 12 -> {
                    System.out.printf("Enter the Number :");
                    int number = in.nextInt();
                    System.out.printf("the count digit of a %d is %d ",number,isCount(number));
                }
                case 13 -> {
                    System.out.printf("Enter the first number : ");
                    int number1 = in.nextInt();
                    System.out.printf("Enter the second number : ");
                    int number2 = in.nextInt();
                    if (number1 == 0 && number2 == 0) {
                        System.out.printf("GCD of 0 and 0 is not defined ");
                    } else {
                        System.out.printf("GCD of %d and %d is %d ", number1, number2, findGcd(number1, number2));
                    }
                }
                case  14 ->{
                    System.out.printf("Enter the Number : ");
                    int number = in.nextInt();
                    if (number <= 0) {
                        System.out.println("Enter a positive number");
                    } else {
                        System.out.printf("Sum of 1-2+3-... up to %d = %d%n", number, sumOddEven(number));
                    }
                }
                case 0 -> System.out.println("Bye!");
                default -> System.out.println("Invalid choice, try again.");
            }
            System.out.println();
        } while (choice != 0);

        in.close();
    }

    static void oddEven(int number) {
        if (number % 2 == 0) {
            System.out.printf("%d is an even number \n", number);
        } else {
            System.out.printf("%d is an odd number \n", number);
        }

    }


    static void largestThreeNumber(int a, int b, int c) {
        if (a >= b) {
            if (a >= c) {
                System.out.printf("%d is the largest number ", a);
            } else {
                System.out.printf("%d is the largest number ", c);
            }
        } else {
            if (b >= c) {
                System.out.printf("%d is the largest number ", b);
            } else {
                System.out.printf("%d is the largest number ", c);
            }
        }
    }

    static long factorialNumber(int number) {
        if (number <= 1) {
            return 1;
        }
        return number * factorialNumber(number - 1);
    }


    static int sumOfDigits(int number) {
        int sum = 0;
        if (number < 0) {
            number = -number;
        }
        while (number > 0) {

            int reminder = number % 10;
            sum = sum + reminder;
            number = number / 10;
        }
        return sum;
    }

    static long reverseNumber(long number) {
        long reverse = 0;
        if (number < 0) {
            number = -number;
        }
        while (number > 0) {
            long reminder = number % 10;
            reverse = reverse * 10 + reminder;
            number = number / 10;
        }
        return reverse;
    }


    static boolean isPalindrome(long number) {
        return number == reverseNumber(number);
    }

    static boolean isPrime(int number) {
        int count = 0;
        for (int i = 1; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                count++;
                if (number / i != i) {
                    count++;
                }
            }

        }
        return count == 2;
    }


    static boolean isArmstrong(int number) {
        int original = number;
        int sum = 0;
        int copynumber = number;
        int count = 0;
        while (copynumber > 0) {
            copynumber = copynumber / 10;
            count++;
        }
        while (number > 0) {
            int reminder = number % 10;
            sum = (int) (sum + Math.pow(reminder, count));
            number = number / 10;
        }
        return sum == original;
    }


    static void fibonacciSeries(int n) {
        long previous = 0;
        long current = 1;
        for (int i = 1; i <= n; i++) {
            System.out.printf("%d ", previous);
            long next = previous + current;
            previous = current;
            current = next;
        }
    }

    static boolean perfectNumber(int number) {
        if (number <= 0) {
            return false;
        }
        int sum = 0;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum = sum + i;
            }
        }
        return sum == number;
    }


  static  boolean isStrong(int number){
        int orginalnumber = number;
        long sum = 0;
      if (number <= 0) return false;
        while (number>0){
            int reminder = number%10;
            sum = sum + factorialNumber(reminder);
            number = number/10;
        }
        return sum==orginalnumber;
  }


  static int isCount(int number){
        int iscount = 0;
        if (number<0){
           number=  Math.abs(number);
        }
        if (number==0){
            return 1;
        }
        while (number>0){
            iscount++;
            number=number/10;
        }

        return iscount;
  }

    static int findGcd(int number1, int number2) {
        number1 = Math.abs(number1);
        number2 = Math.abs(number2);

        if (number1 == 0) {
            return number2;
        }
        if (number2 == 0) {
            return number1;
        }

        int smaller = Math.min(number1, number2);
        int highestDivisor = 1;
        for (int i = 1; i <= smaller; i++) {
            if (number1 % i == 0 && number2 % i == 0) {
                highestDivisor = i;
            }
        }
        return highestDivisor;
    }

    static  int sumOddEven (int number){
        int sum = 0 ;
        for (int i = 1 ; i <= number ; i ++){
            if (i%2!=0){
                sum = sum + i ;
            }
            else {
                sum = sum -i;
            }
        }
        return sum;
    }



}
