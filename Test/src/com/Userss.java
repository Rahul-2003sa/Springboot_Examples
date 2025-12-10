
package com;
import java.util.*;

public class Userss {
      public static void main(String args[]) {
    	  LinkedHashMap<Integer,String> m1=new LinkedHashMap<>();
    	  
    	  Scanner sc=new Scanner(System.in);
    	  
    	  for(int i=0;i<3;i++) {
    		  String line=sc.nextLine();
    		  String parts[]=line.split(" ");
    		  
    		  int key=Integer.parseInt(parts[0]);
    		  String value=parts[1];
    		  
    		  m1.put(key, value);
    		  
    	  }
    	  
    	  System.out.println("Enter the id to delete::");
    	  
    	  int id=sc.nextInt();
    	  if(m1.containsKey(id)) {
    		  m1.remove(id);
    		  System.out.println("Id deleted");
    	  }
    	  else {
    		  System.out.println("Id not Found");
    	  }
    	  
    	  StringBuilder sb=new StringBuilder();
    	  for(Map.Entry<Integer,String>entry : m1.entrySet()) {
    		  sb.append(entry.getKey());
    		  sb.append(" ");
    		  sb.append(entry.getValue());
    		  sb.append(" ");
    		  
    	  }
    	  if(sb.length()>0) {
    		  sb.setLength(sb.length()-1);
    	  }
    	  System.out.println(sb.toString());
      }
}
