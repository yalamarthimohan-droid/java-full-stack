package com.arrays;


public class FindTheLarg {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr= {6,4,8,3,4,2};
		int a=arr[arr.length-1];
		for(int i=arr.length-1;i>=0;i--) {
			if(a<=arr[i]) {
				a=arr[i];
				System.out.print(a+" ");
			}
			
		}
		
		

	}

}
