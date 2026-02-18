package com.arrays;

public class CountEveAndOdd {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		int even = arr[0];
		int odd = arr[0];
		int evcount=0;
		int odcount=0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				even = arr[i];
				evcount++;
				
				System.out.print(even + " ");

			}

		}
		System.out.println("count: "+evcount);
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2!=0) {
				odd=arr[i];
				
				System.out.print(odd+" ");
				odcount++;
				
			}
		}
		System.out.println("count: "+odcount);

	}

}
