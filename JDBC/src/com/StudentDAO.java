package com;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
   private static final String insertQuery="insert into student(rollno,name,age) values(?,?,?)";
   private static final String query="select * from student";

   public boolean insertStudent(Student s) {
	   try(Connection conn=DButil.getConnection();
		   PreparedStatement ps=conn.prepareStatement(insertQuery)){
		   
		   ps.setInt(1,s.getRollno());
		   ps.setString(2, s.getName());
		   ps.setInt(3, s.getAge());
		   
		   int rows=ps.executeUpdate();
		   return rows==1;
	   }catch (Exception e) {
		   System.out.println(e);
		   return false;
	   }
   }
   
   public List<Student> getAllstudents(){
	   List<Student>students=new ArrayList<>();
	   try(Connection conn=DButil.getConnection();
			   PreparedStatement ps=conn.prepareStatement(query);
			   ResultSet rs=ps.executeQuery()){
		   while(rs.next()){
			   int rollno=rs.getInt("rollno");
			   String name=rs.getString("name");
			   int age=rs.getInt("age");
			   Student s=new Student(rollno,name,age);
			   students.add(s);
		   }
		   return students;
	   }catch (Exception e) {
		   System.out.println(e);
		   
	   }
	   return students;
	   
   }
}
