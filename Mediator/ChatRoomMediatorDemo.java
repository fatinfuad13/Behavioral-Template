import java.util.ArrayList;
import java.util.List;

// Mediator Interface
interface ChatMediator {
    void showMessage(String message, User user);
    void addUser(User user);
}

// Concrete Mediator: ChatRoom
class ChatRoom implements ChatMediator {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void showMessage(String message, User sender) {
        for(User user : users) {
            if(user != sender) {
                user.receive(message, sender);
            }
        }
    }
}

// Colleague: User
class User {
    private String name;
    private ChatMediator mediator;

    public User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public void send(String message) {
        System.out.println(name + " sends: " + message);
        mediator.showMessage(message, this);
    }

    public void receive(String message, User sender) {
        System.out.println(name + " received from " + sender.getName() + ": " + message);
    }

    public String getName() {
        return name;
    }
}

// Client
public class ChatRoomMediatorDemo {
    public static void main(String[] args) {
        ChatMediator chatRoom = new ChatRoom();

        User alice = new User("Alice", chatRoom);
        User bob = new User("Bob", chatRoom);
        User charlie = new User("Charlie", chatRoom);

        chatRoom.addUser(alice);
        chatRoom.addUser(bob);
        chatRoom.addUser(charlie);

        alice.send("Hello everyone!");
        bob.send("Hi Alice!");
    }
}
