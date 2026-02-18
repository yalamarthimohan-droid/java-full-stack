package com.constructors;

public class Movie {
	String moviename;
	String hero;
	String heroine;
	int budget;
	Movie(){
		System.out.println("no arg constructure");
		
	}
	Movie(String moviename){
		this();
		System.out.println("one arg constructure");
		this.moviename=moviename;
	}
	Movie(String moviename,String hero){
		this(moviename);
		System.out.println("two arg constructure");
		this.hero=hero;
		
	}
	Movie(String moviename,String hero,String heroine){
		this(moviename,hero);
		System.out.println("three arg constructure");
		this.heroine=heroine;
	}
	Movie(String moviename,String hero,String heroine,int budget){
		this(moviename,hero,heroine);
		System.out.println("four arg constructure");
		this.budget=budget;
	}
	

	public static void main(String[] args) {
		System.out.println("main method started");
		Movie M = new Movie("temper","NTR","kajal",5000000);
		M.display();

	}
	void display() {
		System.out.println("movie name:"+moviename);
		System.out.println("movie hero:"+hero);
		System.out.println("movie heroine:"+heroine);
		System.out.println("movie budget:"+budget);
	}

}
