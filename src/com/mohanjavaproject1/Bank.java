package com.mohanjavaproject1;

public class Bank {
	static int account_no=12031;
	int accountnum;
	String account_holder_name;
	Double balance;
	public static void main(String[] args) {
		Bank B1 = new Bank();
		B1.account_holder_name="mohan";
		B1.balance=9999.9;
		System.out.println("account_no:"+account_no);
		System.out.println("account_holder_name:"+B1.account_holder_name);
		System.out.println("balance:"+B1.balance);
		B1.account_no++;
		B1.account_holder_name="sohan";
		B1.balance=10999.9;
		System.out.println("account_no:"+account_no);
		System.out.println("account_holder_name:"+B1.account_holder_name);
		System.out.println("balance:"+B1.balance);
		B1.account_no++;
		B1.account_holder_name="prasadh";
		B1.balance=20999.9;
		System.out.println("account_no:"+account_no);
		System.out.println("account_holder_name:"+B1.account_holder_name);
		System.out.println("balance:"+B1.balance);
		
		

	}

}
