package abc;

interface HotelService {
    void performService();
}

class AllotRooms implements HotelService {
    public void performService() {
        System.out.println("Allotted the Rooms");
    }
}

class AccessCupboards implements HotelService {
    public void performService() {
        System.out.println("Allotted the Cupboards");
    }
}

class ServeFood implements HotelService {
    public void performService() {
        System.out.println("Provided Food");
    }
}

class ServeDrinks implements HotelService {
    public void performService() {
        System.out.println("Provided Drinks");
    }
}

class Invoice implements HotelService {
    public void performService() {
        System.out.println("Generated Final Bill");
    }
}

class AcceptPayment implements HotelService {
    public void performService() {
        System.out.println("Accepted Payment");
    }
}

public class OpenClosed {
    public static void main(String[] args) {
        System.out.println("Welcome to our hotel");

        HotelService[] services = {
            new AllotRooms(),
            new AccessCupboards(),
            new ServeFood(),
            new ServeDrinks(),
            new Invoice(),
            new AcceptPayment()
        };

        for (HotelService service : services) {
            service.performService();
        }
    }
}
