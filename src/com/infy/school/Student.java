package com.infy.school;

public class Student {

	private int id;
	private String name;
	
	//Non-Parameterized COnstructor
	Student(){
		id=101;
		name="Augusto";
	}
	Student(int id, String name){
		this.id=id;
		this.name=name;
	}
	
	
	public static void main(String[] args) {

		// default constructor 
		Student studentObject1 = new Student();
		System.out.print(studentObject1 .getName() + ": " + studentObject1.getId());
		
		//Paramterized Construcotr
		Student studentObject2 = new Student(103, "Anastasia");
		System.out.print(studentObject2 .getName() + ": " + studentObject2.getId());
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}
}
