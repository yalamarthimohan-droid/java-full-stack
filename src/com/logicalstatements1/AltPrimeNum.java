package com.logicalstatements1;


public class AltPrimeNum {
	static boolean altprimenum(int n) {
		if (n == 0 || n == 1) {
			return false;

		}
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
//		Scanner sc = new Scanner(System.in);
//		System.out.println("enter the number");
//		int n = sc.nextInt();
		int count = 0;
		for (int i = 3; i <= 10; i++) {
			if (altprimenum(i)) {
				count++;
				if (count % 2!= 0) {
					System.out.print(i + " ");
				}
			}

		}

	}

}
