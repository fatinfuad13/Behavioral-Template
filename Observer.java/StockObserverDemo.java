import java.util.ArrayList;
import java.util.List;

// Observer Interface
interface Observer {
    void update(String stockName, double price);
}

// Subject Interface
interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}

// Concrete Subject: Stock
class Stock implements Subject {

    private String name;
    private double price;
    private List<Observer> observers = new ArrayList<>();

    public Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void setPrice(double price) {
        this.price = price;
        notifyObservers();
    }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(name, price);
        }
    }
}

// Concrete Observer: User
class User implements Observer {

    private String name;

    public User(String name) {
        this.name = name;
    }

    public void update(String stockName, double price) {
        System.out.println(name + " has been notified: The price of " 
                           + stockName + " is now " + price);
    }
}

// Client
public class StockObserverDemo {

    public static void main(String[] args) {

        // Create stocks
        Stock googleStock = new Stock("Google", 1500);
        Stock appleStock = new Stock("Apple", 1200);

        // Create users
        User user1 = new User("Alice");
        User user2 = new User("Bob");

        // Users follow stocks
        googleStock.addObserver(user1);
        googleStock.addObserver(user2);

        appleStock.addObserver(user1);

        // Simulate price changes
        System.out.println("Updating Google stock price...");
        googleStock.setPrice(1550);

        System.out.println("\nUpdating Apple stock price...");
        appleStock.setPrice(1250);

        // Unfollow (Alice stops following Google)
        googleStock.removeObserver(user1);

        // Simulate again
        System.out.println("\nUpdating Google stock price again...");
        googleStock.setPrice(1600);
    }
}
