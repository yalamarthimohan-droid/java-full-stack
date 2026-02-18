package com.constructors;

public class Worker {
	int salary;
	String name;
	int exp;
	Worker(int salary,String name,int exp){
		System.out.println("three arg constructure");
		this.name=name;
		this.salary=salary;
		this.exp=exp;
		
	}
	Worker(int salary,String name){
		this(salary,name,3);
        System.out.println("two arg constructure");
        this.name=name;
        
	}
	Worker( int salary){
		this(salary,"mohan");
		System.out.println("one arg constructure");		
	}
	Worker(){
		this(67765);
		System.out.println("no arg constructure");
	}

	public static void main(String[] args) {
		Worker W = new Worker();
		W.display();
		

	}
	void display(){
		System.out.println("salary:"+salary);
		System.out.println("name"+name);
		System.out.println("exp"+exp);
		
	}

}
