package com.arrays;

public class RemoveDuplicate {

	public static void main(String[] args) {

		System.out.println("main method strted");
		int[] arr = { 1, 1, 2, 2, 3, 3, 4, 4, 5, 6, 6 };
		int a = 0;
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] != arr[a]) {
				a++;
				arr[a] = arr[i];
			}

		}
		for (int i = 0; i <= a; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
