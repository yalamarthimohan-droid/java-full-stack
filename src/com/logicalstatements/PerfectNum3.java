package com.logicalstatements;

import java.util.Scanner;

public class PerfectNum3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the num:");
		int n = sc.nextInt();
		

		for(int i=1;i<=n;i++) {
			int sum=0;
			for(int j=1;j<i;j++) {
				if(i%j==0) {
					sum=sum+j;
					
				}
				
			   }
			if(sum==i) {
				
				System.out.println(i);
				
			}
			
		}
		
		

	}

}
