package abc;

interface Person{
	void details();
}

interface Employee{
	void designtion();
}

class Teacherprofile implements Person,Employee{
	public void details() {
		System.out.println("details");
	}
	public void designtion() {
		System.out.println("designation");
	}
}

public class Teacher{
	public static void main(String args[]) {
		Teacherprofile t1=new Teacherprofile();
		t1.designtion();
		t1.details();
	}
}
