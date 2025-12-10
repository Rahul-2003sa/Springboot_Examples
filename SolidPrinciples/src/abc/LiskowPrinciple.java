package abc;

class vehicle{
	public boolean hasEngine() {
		System.out.println("Yes it has engine");
		return true;
	}
	public int noofwheels() {
		System.out.println("Yes it has two wheels");
		return 0;
	}
}

class motorcycle extends vehicle{
	@Override
	public int noofwheels() {
		System.out.println("Yes it has 2 wheels");
		return 2;
	}
	
}

class car extends vehicle{
	@Override
	public int noofwheels() {
		System.out.println("Yes it has 4 wheels");
		return 4;
	}
}

public class LiskowPrinciple {
	public static void main(String args[]) {
		motorcycle m=new motorcycle();
		m.hasEngine();
		m.noofwheels();
		car c=new car();
		c.hasEngine();
		c.noofwheels();
	}
}
