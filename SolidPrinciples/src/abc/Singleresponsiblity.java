package abc;

class Allot{
	public static void Allotrooms(){
		System.out.println("Alloted the Rooms");
	}
}
class Serves{
	public static void servefood(){
		System.out.println("Alloted the Rooms");
	}
}
class invoice{
	public static void givebill(){
		System.out.println("Alloted the Rooms");
	}
}

 public class Singleresponsiblity {
	public static void main(String args[]) {
		System.out.println("Welcome to our hotel");
		Allot.Allotrooms();
		Serves.servefood();
		invoice.givebill();
	}
}

