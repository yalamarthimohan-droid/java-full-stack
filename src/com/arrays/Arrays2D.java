package com.arrays;

public class Arrays2D {

	public static void main(String[] args) {
		System.out.println("main method started");
		int temp;
		int[][] rows = { { 1, 2, 3 },
				{ 4, 5, 6 }, 
				{ 7, 8, 9 }
				};

		for (int i = 0; i < rows.length; i++) {
			for (int j = i + 1; j < rows.length; j++) {
				temp = rows[i][j];
				rows[i][j] = rows[j][i];
				rows[j][i] = temp;
			}

		}

		for (int i = 0; i < rows.length; i++) {
			for (int j = 0; j < rows.length; j++) {
				System.out.print(rows[i][j] + " | ");
			}
			System.out.println();
		}
		System.out.println();
		
		for (int i = 0; i < rows.length; i++) {
			for (int j = rows.length-1; j >=0; j--) {
				System.out.print(rows[i][j] + " | ");
			}
			System.out.println();
		}

	}

}
