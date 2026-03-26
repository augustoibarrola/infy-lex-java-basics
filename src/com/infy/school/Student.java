package com.infy.school;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

		List<String> modifiableList = new ArrayList<>();
		modifiableList.add("Hello");
		modifiableList.add("Goodybye");

		List<String> unmodifiableList = Collections.unmodifiableList(modifiableList);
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
