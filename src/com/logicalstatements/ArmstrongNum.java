package com.logicalstatements;

import java.util.Scanner;

public class ArmstrongNum {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int r = 0;
		int sum = 0;
		int count = 0;
		int temp = n;
		int n1 = n;
		while (n != 0) {
			r = n % 10;
			n = n / 10;
			count++;
		}
		while (temp != 0) {
			r = temp % 10;
			temp = temp / 10;
			int prod = 1;
			for (int i = 1; i <= count; i++) {
				prod = prod * r;

			}
			sum = sum + prod;

		}
		if (n1 == sum) {
			System.out.println("armstrong");

		} else {
			System.out.println("not a armstrong");
		}
		sc.close();
	}

}
