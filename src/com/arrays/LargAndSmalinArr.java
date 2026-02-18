package com.arrays;

public class LargAndSmalinArr {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr = { 10, 9, 8, 7, 6, 5, 15, 4, 3, 2, 1, 11 };
		int max = arr[0];
		int min = arr[0];

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
			if (arr[i] < min) {
				min = arr[i];
			}
		}

		System.out.println("Maximum: " + max);
		System.out.println("Minimum: " + min);
	}
}