// State Interface
interface LightState {
    void change(TrafficLight light);
}

// Context Class
class TrafficLight {

    private LightState state;

    public TrafficLight() {
        state = new RedState(); // start with red
    }

    public void setState(LightState state) {
        this.state = state;
    }

    public void run() {
        while (true) {
            state.change(this);
        }
    }
}

// Concrete State: Red
class RedState implements LightState {

    public void change(TrafficLight light) {

        System.out.println("RED light ON");

        waitSeconds(5);

        light.setState(new YellowState());
    }

    private void waitSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

// Concrete State: Yellow
class YellowState implements LightState {

    public void change(TrafficLight light) {

        System.out.println("YELLOW light ON");

        waitSeconds(2);

        light.setState(new GreenState());
    }

    private void waitSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

// Concrete State: Green
class GreenState implements LightState {

    public void change(TrafficLight light) {

        System.out.println("GREEN light ON");

        waitSeconds(10);

        light.setState(new RedState());
    }

    private void waitSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

// Client
public class TrafficLightDemo {

    public static void main(String[] args) {

        TrafficLight light = new TrafficLight();
        light.run();   // starts infinite cycle
    }
}
