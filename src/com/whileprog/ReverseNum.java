package com.whileprog;

import java.util.Scanner;

public class ReverseNum {
	static int reversenum(int n) {
		int rev = 0;
		int r = 0;
		while (n != 0) {
			r = n % 10;
			n = n / 10;
			rev = rev * 10 + r;

		}

		return rev;
	}

	public static void main(String[] args) {
		System.out.println("main method tarted");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int n1 = reversenum(n);
		System.out.println(n1);

		sc.close();
	}

}
