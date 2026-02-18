package com.methods;
import java.util.Scanner;
public class DemoMethod1 {

	public static void main(String[] args) {
		DemoMethod1 D = new DemoMethod1();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter your first name:");
		String firstname=sc.nextLine();
		
		System.out.println("enter your last name");
		String lastname=sc.next();
		
		System.out.println("enter your age:");
		int Age=sc.nextInt();
		
		System.out.println("enter your hight:");
		float Hight=sc.nextFloat();
		
		System.out.println("enter your weight:");
		double Weight = sc.nextDouble();
		
//		System.out.println("enter your gender");
//		char Gender = sc.charAT(0);
		
		System.out.println("enter your mobileNo:");
		long MobileNo=sc.nextLong();
		
		System.out.println("enter your pincode:");
		short pincode=sc.nextShort();
		
		System.out.println("student info:");
		boolean info=sc.nextBoolean();
		
		
		D.name(firstname,lastname);
		D.age(Age);
		D.Hight(Hight);
		D.weight(Weight);
		D.mobileno(MobileNo);
//		D.Gender(gender);
		D.pincode(pincode);
		D.info(info);
		sc.close();
	}
	void name(String firstname,String lastname) {
		System.out.println("student details");
		System.out.println(firstname+"  "+lastname);
		
	}
	void age(int Age) {
		System.out.println("age:"+Age);
	}
	void Hight(float Hight) {
		System.out.println("hight:"+Hight);
	}
	void weight(double Weight) {
		System.out.println("Weight:"+Weight);
		
	}
//	void gender(char gender) {
//		System.out.println("enter your gender:"+gender);
//	}
	void mobileno(long MobileNo) {
		System.out.println("enter your mobileNo:"+MobileNo);
		
	}
	
	void pincode(short pincode) {
		System.out.println("enter your pincode:"+pincode);
	}
	void info(boolean info) {
		System.out.println("student information:"+info);
		
	}

}
