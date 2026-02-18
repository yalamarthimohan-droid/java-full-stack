package com.arrays;

import java.util.Scanner;

public class ReadDataFromConsl {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size");
		int size = sc.nextInt();
		System.out.println("enter the number");
		int[] arr = new int[size];
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		for (int a : arr) {
			System.out.print(a+" ");
		}
		sc.close();
	}

}
