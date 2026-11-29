package observerpattern;

// Defines how observers receive notifications.
public interface LibraryObserver {

    // Receives a notification from the subject.
    void update(String message);
}