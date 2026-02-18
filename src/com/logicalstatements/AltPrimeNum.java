package com.logicalstatements;

import java.util.Scanner;

public class AltPrimeNum {
	static boolean altprimenum(int n) {
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i <= n % 2; i++) {
			if(n%i==0) {
				return false;
			}

		}
	return true;	
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		int count = 0;
		for (int i = 1; i <= 50; i++) {
			if (altprimenum(i)) {
			    count++;
				if (i % 2 != 0) {
					System.out.print(i + " ");

				}
			}

		}

	}

}
