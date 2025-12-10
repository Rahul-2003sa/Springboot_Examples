package com;

import java.util.List;

public class Demo {
	public static void main(String args[]) {
		Student s1=new Student(101,"Rahul",22);
		System.out.println("Saving student data..........");
		StudentDAO dao=new StudentDAO();
		boolean ok=dao.insertStudent(s1);
		
		if(ok) {
			System.out.println("Successfully added into the student account");
		}
		else {
			System.out.println("failed to save in student");
		} 
		
		  List<Student> list = dao.getAllstudents();

	        for (Student s : list) {
	            System.out.println(s);
	        }
	}
}
