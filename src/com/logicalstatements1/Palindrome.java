package com.logicalstatements1;

import java.util.Scanner;

public class Palindrome {
	
	

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int temp=n;
		int rev=0;
		int r = 0;
		
		while (n != 0) {
			r = n % 10;
			n = n / 10;
			rev = rev * 10 + r;
		}
		
		
		if(temp==rev) {
			System.out.println(rev+" palindrome ");
		}
		else {
			System.out.println(rev+" not a pelindrome");
		}
		
			
		
     sc.close();
	}

}
