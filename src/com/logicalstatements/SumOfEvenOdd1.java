package com.logicalstatements;

import java.util.Scanner;

public class SumOfEvenOdd1 {
	static int sumofevenodd(int n) {
		int r=0;
		int evsum=0;
		int odsum=0;
		
		while(n!=0) {
			r=n%10;
			n=n/10;
			if(r%2==0) {
				evsum=evsum+r;
			}else {
				odsum=odsum+r;
			}
		}
	return odsum-evsum;	
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int sum = sumofevenodd(n);
		System.out.println(sum);
     sc.close();
	}
	

}
