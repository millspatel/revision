package arrays.array2d;

import java.util.Scanner;

/*
 * Arrays #15 - Matrix Multiplication
 * Reads the size and numbers of two matrices A and B, then prints A x B.
 *
 * How does matrix multiplication work?
 * It is not like addition: you do not multiply the numbers in the same position.
 * To get the number at row i, column j of the answer, take row i of A and
 * column j of B, multiply them pair by pair and add up the products:
 *     answer[i][j] = a[i][0]*b[0][j] + a[i][1]*b[1][j] + ... (one pair per column of A)
 *
 * Size rule:
 * - A x B is only possible when the columns of A equal the rows of B,
 *   otherwise the pairs do not line up and it prints "Invalid input !!".
 * - The answer has A's rows and B's columns: (2x3) x (3x2) -> 2x2.
 * - Order matters: A x B is usually not the same as B x A.
 *
 * Example, answer[0][0] for the input below:
 *   row 0 of A = 1 2 3, column 0 of B = 7 9 11
 *   1*7 + 2*9 + 3*11 = 7 + 18 + 33 = 58
 *
 * Input : A is 2x3 = 1 2 3 / 4 5 6
 *         B is 3x2 = 7 8 / 9 10 / 11 12
 * Output:   58  64
 *          139 154
 *
 * Input : A is 2x3, B is 2x3   ->  Output: Invalid input !!
 */
public class MatrixMultiplication {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the rows and columns of A : ");
        int aRows = in.nextInt();
        int aCols = in.nextInt();
        System.out.print("Enter the rows and columns of B : ");
        int bRows = in.nextInt();
        int bCols = in.nextInt();

        System.out.printf("Enter the matrix for A (%d x %d) : %n", aRows, aCols);
        int[][] a = readMatrix(in, aRows, aCols);

        System.out.printf("Enter the matrix for B (%d x %d) : %n", bRows, bCols);
        int[][] b = readMatrix(in, bRows, bCols);

        if (aCols!=bRows){
            System.out.println("Invalid input !!");

        }
        else {
            int[][] multiplication = multiplicationOfMatrix(a, b , aRows,bCols,aCols);
            for (int i = 0 ; i< multiplication.length ; i++){
                for (int j = 0 ; j<multiplication[i].length ; j++){
                    System.out.printf("%4d",multiplication[i][j]);
                }

                System.out.println();
            }
        }

        in.close();
    }

    // reads a matrix of any size, row by row
    static int[][] readMatrix(Scanner in, int rows, int cols) {
        int[][] m = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m[i][j] = in.nextInt();
            }
        }
        return m;
    }

    static int[][] multiplicationOfMatrix(int[][] a, int[][] b,int arows , int bcols , int acols) {

        int [][] multi = new int[arows][bcols];
        for (int i = 0 ; i<multi.length; i++){
            for (int j = 0 ; j< multi[i].length ; j++){
                for (int k = 0 ;  k <acols ; k++){
                    multi[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return multi ;
    }
}
