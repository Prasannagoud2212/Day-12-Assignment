package com.codegnan.arrays;

import java.util.Scanner;

public class Print2DArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		  System.out.println("Enter the number of Rows");
		  int rows = scanner.nextInt();
		  System.out.println("Enter the number of Columns");
		  int colunms = scanner.nextInt();
		  int[][] a = new int[rows][colunms];
		  System.out.println("Enter the elements");
			for(int i=0;i<rows;i++) {
			for(int j=0;j<colunms;j++) {
			a[i][j]=scanner.nextInt();
			}
			}
			
			System.out.println( "print the elements");
			for(int i=0;i<a.length;i++) {
				for(int j=0;j<a[i].length;j++) {
					System.out.print(a[i][j]+" ");
				}
				System.out.println();
	     scanner.close();
			}
	}
}