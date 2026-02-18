package com.arrays;

public class SumOfAllElements {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr= {1,2,3,4,5,6,9};
		int sum=0;
		for(int i =0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		System.out.println(sum);

	}

}
