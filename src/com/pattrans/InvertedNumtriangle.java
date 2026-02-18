package com.pattrans;

public class InvertedNumtriangle {

	public static void main(String[] args) {
		System.out.println("main method started");
		int n=5;
		for(int i=0;i<=n;i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}

	}

}
