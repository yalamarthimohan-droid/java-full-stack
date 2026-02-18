package com.logicalstatements;

import java.util.Scanner;

public class PrimeNumPos {
	static boolean isprime(int n) {
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i <= n/2 ; i++) {
			if(n%i==0) {
				return false;
			}

		}
	return true;	
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int count = 0;
		for (int i = 0; i <= 50; i++) {
			if (isprime(i)) {
				count++;
				if (count == n) {
					System.out.print("Postion "+n+" is "+i);
				}
			}
		}
//	sc.close();	
	}

}
