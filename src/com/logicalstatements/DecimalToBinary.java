package com.logicalstatements;

import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		int r=0;
		String bv="";
		while(n!=0) {
			r=n%2;
			n=n/2;
			bv=r+bv;
		}
		System.out.println(bv+" ");
	}

}
