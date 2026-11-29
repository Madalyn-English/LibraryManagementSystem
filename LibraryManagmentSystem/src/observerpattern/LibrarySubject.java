package observerpattern;

// Defines the operations for managing and notifying observers.
public interface LibrarySubject {

    // Registers an observer.
    void addObserver(LibraryObserver observer);

    // Removes an observer.
    void removeObserver(LibraryObserver observer);

    // Sends a notification to registered observers.
    void notifyObservers(String message);
}