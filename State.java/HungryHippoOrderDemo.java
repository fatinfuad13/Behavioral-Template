// State Interface
interface OrderState {
    void confirm();
    void ship();
    void deliver();
    void cancel();
}

// Context Class
class Order {

    private OrderState state;

    public Order() {
        setState(new PlacedState(this));
        System.out.println("Order placed.");
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void confirm() {
        state.confirm();
    }

    public void ship() {
        state.ship();
    }

    public void deliver() {
        state.deliver();
    }

    public void cancel() {
        state.cancel();
    }
}

// Concrete State 1: Placed
class PlacedState implements OrderState {

    private Order order;

    public PlacedState(Order order) {
        this.order = order;
    }

    public void confirm() {
        System.out.println("Order confirmed.");
        order.setState(new ConfirmedState(order));
    }

    public void ship() {
        System.out.println("Cannot ship before confirmation.");
    }

    public void deliver() {
        System.out.println("Cannot deliver before shipping.");
    }

    public void cancel() {
        System.out.println("Order cancelled.");
        order.setState(new CancelledState(order));
    }
}

// Concrete State 2: Confirmed
class ConfirmedState implements OrderState {

    private Order order;

    public ConfirmedState(Order order) {
        this.order = order;
    }

    public void confirm() {
        System.out.println("Order already confirmed.");
    }

    public void ship() {
        System.out.println("Order shipped.");
        order.setState(new ShippedState(order));
    }

    public void deliver() {
        System.out.println("Cannot deliver before shipping.");
    }

    public void cancel() {
        System.out.println("Order cancelled.");
        order.setState(new CancelledState(order));
    }
}

// Concrete State 3: Shipped
class ShippedState implements OrderState {

    private Order order;

    public ShippedState(Order order) {
        this.order = order;
    }

    public void confirm() {
        System.out.println("Order already shipped.");
    }

    public void ship() {
        System.out.println("Order already shipped.");
    }

    public void deliver() {
        System.out.println("Order delivered.");
        order.setState(new DeliveredState(order));
    }

    public void cancel() {
        System.out.println("Cannot cancel after shipping.");
    }
}

// Concrete State 4: Delivered
class DeliveredState implements OrderState {

    private Order order;

    public DeliveredState(Order order) {
        this.order = order;
    }

    public void confirm() {
        System.out.println("Order already delivered.");
    }

    public void ship() {
        System.out.println("Order already delivered.");
    }

    public void deliver() {
        System.out.println("Order already delivered.");
    }

    public void cancel() {
        System.out.println("Cannot cancel delivered order.");
    }
}

// Concrete State 5: Cancelled
class CancelledState implements OrderState {

    private Order order;

    public CancelledState(Order order) {
        this.order = order;
    }

    public void confirm() {
        System.out.println("Order is cancelled.");
    }

    public void ship() {
        System.out.println("Order is cancelled.");
    }

    public void deliver() {
        System.out.println("Order is cancelled.");
    }

    public void cancel() {
        System.out.println("Order already cancelled.");
    }
}

// Client
public class HungryHippoOrderDemo {

    public static void main(String[] args) {

        Order order = new Order();

        order.confirm();
        order.ship();
        order.deliver();

        // Invalid transition test
        order.cancel();
    }
}
