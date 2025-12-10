package com;

public class Student {
	private int rollno;
	private String name;
	private int age;
	
	void setRollno(int rollno) {
		this.rollno=rollno;
	}
	void setName(String name) {
		this.name=name;
	}
	void setAge(int age) {
		this.age=age;
	}
	int getRollno() {
		return rollno;
	}
	String getName() {
		return name;
	}
	int getAge() {
		return age;
	}
	public Student(int rollno,String name,int age) {
		this.rollno=rollno;
		this.name=name;
		this.age=age;
	}
	public String toString() {
		return "Name : "+name+" Roll No: "+rollno+"age: "+age;
	}
}
