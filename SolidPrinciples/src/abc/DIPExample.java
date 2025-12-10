package abc;

// Abstractions (Interfaces)
interface Cooks {
    void cooking();
}

interface Serv {
    void serving();
}

interface Cleans {
    void cleaning();
}

// Low-level modules (Concrete classes)
class Chef implements Cooks {
    public void cooking() {
        System.out.println("Chef is cooking...");
    }
}

class Waiter implements Serv {
    public void serving() {
        System.out.println("Waiter is serving...");
    }
}

class Cleaner implements Cleans {
    public void cleaning() {
        System.out.println("Cleaner is cleaning...");
    }
}

// High-level module (Depends on abstractions, not concrete classes)
class RestaurantManager{
    private Cooks cookStaff;
    private Serv serveStaff;
    private Cleans cleanStaff;

    // Constructor Dependency Injection
    public RestaurantManager(Cooks cookStaff, Serv serveStaff, Cleans cleanStaff) {
        this.cookStaff = cookStaff;
        this.serveStaff = serveStaff;
        this.cleanStaff = cleanStaff;
    }

    public void runRestaurant() {
        cookStaff.cooking();
        serveStaff.serving();
        cleanStaff.cleaning();
    }
}

// Main class
public class DIPExample {
    public static void main(String[] args) {
        System.out.println("Restaurant is running...");

        // Inject dependencies
        Cooks chef = new Chef();
        Serv waiter = new Waiter();
        Cleans cleaner = new Cleaner();

        RestaurantManager manager = new RestaurantManager(chef, waiter, cleaner);
        manager.runRestaurant();
    }
}
