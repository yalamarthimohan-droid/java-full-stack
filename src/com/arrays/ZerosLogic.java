package com.arrays;

public class ZerosLogic {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[][] rows = { { 0, 2, 3 }, { 4, 5, 5 }, { 0, 2, 0 } };
		int n = rows.length;

		boolean[] a = new boolean[n];
		boolean[] b = new boolean[n];

		for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (rows[i][j] == 0) {
                    a[i] = true;
                    b[j] = true;
                }
            }
        }
//		int mid = n / 2;
		 for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                if (a[i] || b[j]) {
	                    rows[i][j] = 0;
	                }
	            }
	        }
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(rows[i][j]+" ");
			}
			System.out.println();
		}

	}

}
