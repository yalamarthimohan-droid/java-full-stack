package com.logicalstatements;

import java.util.Scanner;

public class BinaryToDecimal {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		int dv=0;
		int r=0;
		int power=0;
		while(n!=0) {
			r=n%10;
			n=n/10;
			dv=dv+r*((int)Math.pow(2, power));
			power++;
			
		}
		System.out.println(dv+" ");
		
    sc.close();
	}

}
