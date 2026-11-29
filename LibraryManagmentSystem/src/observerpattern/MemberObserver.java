package observerpattern;

// Represents a library member who receives notifications.
public class MemberObserver implements LibraryObserver {

    private String name;

    public MemberObserver(String name) {
        this.name = name;
    }

    // Displays a notification for the library member.
    @Override
    public void update(String message) {
        System.out.println(name + " received notification: " + message);
    }
}