package com.sonu.interview;

import java.util.Scanner;

public class MatrixOperation{
	
    public static void main(String[] args) {
    	
    	//write 2D array to store matrix data
        Scanner sc = new Scanner(System.in);
         
        System.out.println("enter number of Rows");
        int row = sc.nextInt();
         
        System.out.println("enter number Of Columns");
        int col = sc.nextInt();
         
        int[][] matrix = new int[row][col];
        System.out.println("Enter Matrix Data");
        
        for (int i = 0; i < row; i++){
            for (int j = 0; j < col; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
         
        System.out.println("Matrix Formate : ");
        for (int i = 0; i < row; i++){
            for (int j = 0; j < col; j++){
                System.out.print(matrix[i][j]+"\t");
            }
             
            System.out.println();
        }
    }
}
/* OUTPUT:- 
enter number of Rows
2
enter number Of Columns
3
Enter Matrix Data
4
5
7
8
1
2
Matrix Formate : 
4	5	7	
8	1	2	
*/