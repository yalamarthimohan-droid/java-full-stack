package com.logicalstatements;

import java.util.Scanner;

public class StrongNum {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		int r = 0;
		int sum = 0;
		int temp = n;
		while (n != 0) {
			int fact = 1;
			r = n % 10;
			n = n / 10;
			for (int i = r; i >= 1; i--) {
				fact = fact * i;

			}
			sum = sum + fact;
			
		}
		if (temp == sum) {
			System.out.println("Strong Number: "+sum);
		} else {
			System.out.println("Not a Strong Number");
		}

		sc.close();
	}

}
