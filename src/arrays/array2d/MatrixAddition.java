package arrays.array2d;

import java.util.Arrays;
import java.util.Scanner;

/*
 * Arrays #14 - Matrix Addition & Transpose
 * Reads two 3x3 matrices, then prints their sum and the transpose of the first one.
 *
 * What is a matrix?
 * A grid of numbers, stored in Java as a 2D array (int[][]).
 * a[i][j] is the number in row i, column j (both start at 0).
 *
 * Matrix addition:
 * Add the numbers that sit in the same position: sum[i][j] = a[i][j] + b[i][j].
 * Both matrices must be the same size.
 *
 * Transpose:
 * Rows become columns: the number at [i][j] moves to [j][i].
 * Row 0 of A (1 2 3) becomes column 0 of the transpose.
 *
 * Input : A = 1 2 3 / 4 5 6 / 7 8 9
 *         B = 9 8 7 / 6 5 4 / 3 2 1
 * Output: the sum of matrix A and B is :
 *           10  10  10
 *           10  10  10
 *           10  10  10
 *         the transpose of A is :
 *            1   4   7
 *            2   5   8
 *            3   6   9
 */
public class MatrixAddition {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the matrix for A : ");
        int[][] a = new int[3][3];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                a[i][j] = in.nextInt();
            }
        }

        System.out.println("Enter the matrix for B : ");
        int[][] b = new int[3][3];
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                b[i][j] = in.nextInt();
            }

        }

        System.out.println("the sum of matrix A and B  is :");
        int [][] sum = sumOfMatrix(a,b);
        for (int i = 0 ; i < sum.length ; i++){
            for (int j= 0 ; j<sum[i].length ; j++){
                System.out.printf("%4d",sum[i][j]);
            }
            System.out.println();
        }

        System.out.println("the transpose of A  is :");

        int [] [] transpose = transposeOfMatrix(a);
        for (int i = 0 ; i < transpose.length ; i++){
            for (int j= 0 ; j<transpose[i].length ; j++){
                System.out.printf("%4d",transpose[i][j]);
            }
            System.out.println();
        }


    }


    static int[][] sumOfMatrix(int[][] a, int[][] b) {
        int [][] sum = new int[a.length][a.length];
        for (int i = 0 ; i <sum.length ; i++ ){
            for (int j = 0 ; j<sum[i].length ; j++){
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        return sum;
    }

    static  int [][] transposeOfMatrix(int [][] matrix){
        int [] [] transpose = new int[matrix.length][matrix.length];
        for (int i = 0  ;  i < transpose.length  ; i++){
            for (int j = 0 ; j< transpose[i].length ; j++){
                transpose[j][i] = matrix[i][j];
            }
        }

        return  transpose;
    }

}