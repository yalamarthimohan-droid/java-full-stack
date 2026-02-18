package com.arrays;

public class SelectionSort {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr = { 50, 30, 40, 60, 5, 10, 70 };
		for (int i = 0; i < arr.length - 1; i++) {
			int min=i;
			for (int j = i+1; j < arr.length; j++) {
				if (arr[j ] < arr[min]) {
					min=j;
					
				}

			}
			int temp=arr[i];
			
			arr[i] = arr[min];
			arr[min] = temp;

		}
		System.out.println("sorted array");
		for (int n : arr) {
			System.out.print(n + " ");
		}

	}

}
