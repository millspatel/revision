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

}
