package com.methods;

public class Bank1 {

	double balance;

	double deposite(double amount) {
		System.out.println(balance);
		balance = (amount + balance);
		System.out.println(balance);
		return balance;

	}

	double withdraw(double amount) {
		System.out.println(balance);
		balance = (amount - balance);
		System.out.println(balance);
		return balance;
	}

	static void balanceEnquire(Bank acc) {
		System.out.println(acc.balance);

	}
class BankAccount {

		public static void main(String[]arg) {
			Bank1 B = new Bank1();
			double depositeamount=B.deposite(2000);
			System.out.println("after deposite:"+depositeamount);
			double withdrawamount=B.withdraw(3000);
			System.out.println("after withdraw:"+withdrawamount);
//			System.out.println("current balance:"+Bank1.balanceEnquire(B));
		}
	}
}
