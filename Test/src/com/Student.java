package com;
import java.util.*;
import java.lang.*;
class Details {
	int id;
	String name;
	String email;
	public Details(int id,String name,String email) {
		this.id=id;
		this.name=name;
		this.email=email;
	}
	public String toString() {
		return ""+id+" "+name+" "+email+" ";
	}
}

public class Student{
	public static void main(String args[]) {
		LinkedHashMap<Integer,Details> map=new LinkedHashMap<>();
		map.put(101,new Details(101,"Bharath","bharath@gmail.com"));
		map.put(102,new Details(102,"Abdul","abdul@gmail.com"));
		map.put(103,new Details(103,"varun","varun@gmail.com"));
		map.put(104,new Details(104,"pavan","pavan@gmail.com"));
		
		
		
		for(Details it:map.values()) {
			System.out.println(it);
		}
		System.out.println("Enter id to check::");
		Scanner sc=new Scanner (System.in);
		int idpresent=sc.nextInt();
		
		if(map.containsKey(idpresent)) {
			System.out.println("Id is present");
		}
		else {
			System.out.println("Id is not present");
		}
		
		
	}
}
