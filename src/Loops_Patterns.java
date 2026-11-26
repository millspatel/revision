import java.util.Scanner;

public class Loops_Patterns {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int choice;

        do {
            System.out.println();
            System.out.println("===== Loops & Patterns =====");
            System.out.println("1. Multiplication Table");
            System.out.println("2. Sum of First N Numbers");
            System.out.println("3. Right Triangle Star Pattern");
            System.out.println("4. Number Triangle Pattern");
            System.out.println("5. Inverted Star Pattern");
            System.out.println("6. Rectangular Star Pattern");
            System.out.println("7. Hollow Rectangular Pattern");
            System.out.println("8. Pyramid Pattern");
            System.out.println("9. Numerical Rectangular Pattern");
            System.out.println("10. Numerical Pyramid Pattern");
            System.out.println("11. Rotating Number Square");
            System.out.println("12. 1-2 Checkerboard Square");
            System.out.println("13. Palindrome Number Pyramid");
            System.out.println("0. Exit");
            System.out.printf("Enter your choice : ");
            choice = in.nextInt();

            switch (choice) {
                case 1 -> isMultiplication(readNumber(in));
                case 2 -> {
                    int number = readNumber(in);
                    System.out.printf("the sum of first %d is %d%n", number, isFirst(number));
                }
                case 3 -> isRightTriangle(readNumber(in));
                case 4 -> isRightTriangleNumber(readNumber(in));
                case 5 -> isRightInvertedTriangle(readNumber(in));
                case 6, 7 -> {
                    System.out.printf("Enter the number of rows : ");
                    int width = in.nextInt();
                    System.out.printf("Enter the number of columns : ");
                    int length = in.nextInt();
                    if (choice == 6) {
                        isRectanglepattern(width, length);
                    } else {
                        isHollowRectangle(width, length);
                    }
                }
                case 8 -> isPyramid(readNumber(in));
                case 9 -> numberRectangle2(readNumber(in));
                case 10 -> numericalPyramid(readNumber(in));
                case 11 -> numberSquare(readNumber(in));
                case 12 -> squareNumber(readNumber(in));
                case 13 -> numericalPyramid3(readNumber(in));
                case 0 -> System.out.println("Bye!");
                default -> System.out.println("Invalid choice, try again.");
            }
            System.out.println();
        } while (choice != 0);

        in.close();
    }

    static int readNumber(Scanner in) {
        System.out.printf("Enter the number : ");
        return in.nextInt();
    }

    static void isMultiplication(int number){

        for (int i =1; i<=10;i++){
            System.out.printf("%d x %d = %d",number,i,number*i);
            System.out.println();
        }
    }

    static  int isFirst(int number ){
        int sum =0;
        for (int i = 1 ; i<= number; i++){
             sum = sum + i;
        }
        return sum;
    }

    static  void isRightTriangle(int number ){
        for (int i = 1 ; i <= number; i++){
          for (int j = 1 ; j <=i  ; j++){
              System.out.printf("* ");
          }
            System.out.println();
        }

    }


    static  void isRightTriangleNumber(int number ){
        for (int i = 1 ; i <= number; i++){
            for (int j = 1 ; j <=i  ; j++){
                System.out.printf("%d ", j );
            }
            System.out.println();
        }

    }


    static  void isRightInvertedTriangle(int number ){
        for (int i = number ; i >= 1; i--){
            for (int j = 1 ; j <=i  ; j++){
                System.out.printf("* ");
            }
            System.out.println();
        }

    }


    static  void isRectanglepattern(int width  , int length) {
        for (int i = 1; i <= width; i++) {
            for (int j = 1; j <= length; j++) {
                System.out.printf("* ");
            }
            System.out.println();
        }
    }


        static void isHollowRectangle(int width , int length){
            for (int i =1 ; i<= width ; i++){
                for (int j =1 ; j<= length ; j++) {
                    if (i == 1 || i == width || j == 1 || j == length) {
                        System.out.printf("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
                System.out.println();
        }
    }



    static void isPyramid(int number){
        for (int i = 1 ; i<= number ;i++){
            for (int j = 1 ; j<=(number-i);j++){
                System.out.print("  ");
            }
            for (int k = 1 ; k<=(2*i-1); k++){
                System.out.printf("* ");
            }
            System.out.println();
        }
    }


    static void numberSquare(int number){
        for (int i = 1 ; i <= number ; i++){
            for (int j = i ; j<=number ;j++){
                System.out.printf("%d ",j);
            }

            for (int k =1 ; k<= (i-1); k++ ){
                System.out.printf("%d ",k);
            }
            System.out.println(" ");

        }
    }


    static  void squareNumber(int number){
        for (int i =1 ; i<=number  ; i++){
            for (int j = 1 ; j<= number ; j++){
                if ((i+j)%2==0){
                    System.out.printf("1 ");
                }
                else {
                    System.out.printf("2 ");
                }
            }
            System.out.println(" ");
        }
    }


    static  void numberRectangle2(int number){
        for (int i = 1 ; i <= number ; i++){
            for (int j = 1 ; j<=number ; j++){
                System.out.printf("%d ",j);
            }
            System.out.println(" ");
        }
    }

    static  void numericalTriangle(int number ){
        for (int i = 1 ; i<= number; i++){
            for (int j = 1 ; j<=i;j++){
                System.out.printf("%d ",j);
            }
            System.out.println(" ");
        }
    }



    static  void numericalPyramid(int number){
        for (int i = 1 ; i<= number ; i++){
            for (int j=1 ; j<=(number-i); j++){
                System.out.print("  ");
            }
            for (int k = 1 ; k<=(2*i-1); k++){
                System.out.printf("%d ",k);
            }

            System.out.println(" ");
        }
    }

    static void numericalPyramid2(int number){
        for (int i = 1 ; i<= number ; i++){
            for (int j=1 ; j<=(number-i); j++){
                System.out.print("  ");
            }
            for (int k = 1 ; k<=(2*i-1); k++){
                System.out.printf("%d ",k);
            }

            System.out.println(" ");
        }
    }


    static  void numericalPyramid3(int number){
        for (int i = 1 ; i<= number ; i++){
            for (int j=1 ; j<=(number-i); j++){
                System.out.print(" ");
            }
            for (int l = 1 ; l <= i ; l++){
                System.out.printf("%d",l);
            }
            for (int m = i-1 ; m>=1 ; m--){
                System.out.printf("%d",m);
            }
            System.out.println();
        }
    }
}








