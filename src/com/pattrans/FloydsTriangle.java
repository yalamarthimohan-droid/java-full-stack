package com.pattrans;

public class FloydsTriangle {

	public static void main(String[] args) {
		System.out.println("main method started");
		int n=4;
		int num=1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(num+" ");
				num++;
			}
			System.out.println();
		}

	}

}
