package com.arrays;

public class FindMaxNum {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr = { 5, 6, 7, 8, 9, 4, 3, 2, 1 };
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];

			}

		}
		System.out.println(max);

	}

}
