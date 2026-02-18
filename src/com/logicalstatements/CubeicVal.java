package com.logicalstatements;
import java.util.Scanner;

public class CubeicVal {
	static void cubeicval(int n) {
		for (int i=1;i<=n;i++) {
			int cube=i*i*i;
			System.out.println(cube);
			
		}
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		
		
		cubeicval(n);

	}

}
