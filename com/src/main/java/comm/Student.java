package comm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="students")
public class Student {
	@Id
	@Column(name="rollno")
    private int rollno;
	@Column(name="name")
    private String name;
	@Column(name="age")
    private int age;
    
    public Student(int rollno,String name,int age) {
    	this.rollno=rollno;
    	this.name=name;
    	this.age=age;
    }
    public int getRollno() {
    	return rollno;
    }
    public String getName() {
    	return name;
    }
    public int getAge() {
    	return age;
    }
    public String toString() {
    	return "Name : "+name+"Age :"+age+"Roll No: "+rollno;
    }
}
