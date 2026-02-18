package com.constructors;

public class Employee {
	int salary;
	String name;
	int rollno;
	String role;
	
	Employee(){
		System.out.println("no arg constructure");
		
	}
	
	Employee(int salary){
		System.out.println("one arg constrcture");
		this.salary=salary;
		
	}
	Employee(int salary,String name){
		this(salary);
		System.out.println("two arg constructure");
		this.name=name;
		
		
	}
	Employee(int salary,String name,int rollno){
		this(salary,name);
		System.out.println("three arg constructure");
		this.rollno=rollno;
	}
	Employee(int salary,String name,int rollno,String role){
		this(salary,name,rollno);
		System.out.println("four arg constucture");
		this.role=role;
		
	}
	void display() {
		System.out.println(salary);
		System.out.println(name);
		System.out.println(rollno);
		System.out.println(role);
		}
	
	
	

	public static void main(String[] args) {
		Employee E = new Employee(40000,"mohan",789,"developer");
		E.display();
		

	}

}
