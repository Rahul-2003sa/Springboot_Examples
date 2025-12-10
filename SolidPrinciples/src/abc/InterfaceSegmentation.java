package abc;


interface cook{
	void cooking();
}
interface serve{
	void serving();
}
interface clean{
	void cleaning();
}

class chef implements cook{
	public void cooking() {
		System.out.println("cooking......");
	}
}
class waiter implements serve{
	public void serving() {
		System.out.println("serving......");
	}
}
class cleaner implements clean{
	public void cleaning() {
		System.out.println("cleaning......");
	}
}
public class InterfaceSegmentation {
	public static void main(String args[]) {
		System.out.println("running...");
		chef c=new chef();
		c.cooking();
		waiter s=new waiter();
		s.serving();
		cleaner cl=new cleaner();
		cl.cleaning();
	}
}
