// Command Interface
interface Command {
    void execute();
    void undo();
}

// Receiver: Light
class Light {
    public void on() {
        System.out.println("Light turned ON");
    }
    public void off() {
        System.out.println("Light turned OFF");
    }
}

// Receiver: Fan
class Fan {
    public void on() {
        System.out.println("Fan turned ON");
    }
    public void off() {
        System.out.println("Fan turned OFF");
    }
}

// Concrete Command: LightOnCommand
class LightOnCommand implements Command {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
    public void undo() { light.off(); }
}

// Concrete Command: LightOffCommand
class LightOffCommand implements Command {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
    public void undo() { light.on(); }
}

// Concrete Command: FanOnCommand
class FanOnCommand implements Command {
    private Fan fan;
    public FanOnCommand(Fan fan) { this.fan = fan; }
    public void execute() { fan.on(); }
    public void undo() { fan.off(); }
}

// Concrete Command: FanOffCommand
class FanOffCommand implements Command {
    private Fan fan;
    public FanOffCommand(Fan fan) { this.fan = fan; }
    public void execute() { fan.off(); }
    public void undo() { fan.on(); }
}

// Invoker: RemoteControl
class RemoteControl {
    private Command slot;
    private Command lastCommand;

    public void setCommand(Command command) { this.slot = command; }
    public void pressButton() {
        slot.execute();
        lastCommand = slot;
    }
    public void pressUndo() {
        if(lastCommand != null) {
            lastCommand.undo();
        }
    }
}

// Client
public class SmartHomeCommandDemo {
    public static void main(String[] args) {
        Light light = new Light();
        Fan fan = new Fan();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        Command fanOn = new FanOnCommand(fan);

        RemoteControl remote = new RemoteControl();

        remote.setCommand(lightOn);
        remote.pressButton();   // Light ON
        remote.pressUndo();     // Light OFF

        remote.setCommand(fanOn);
        remote.pressButton();   // Fan ON
    }
}
