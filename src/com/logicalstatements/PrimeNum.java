package com.logicalstatements;

import java.util.Scanner;

public class PrimeNum {
	static void primenum(int n) {

		for (int i = 2; i <= n; i++) {
			boolean isprimenum = true;

			for (int j = 2; j * j <= i; j++) {

				if (i % j == 0) {
					isprimenum = false;
					break;

				}

			}
			if (isprimenum) {
				System.out.print(i + " ");

			}

		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();

		primenum(n);

	}

}
