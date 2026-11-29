package observerpattern;

import java.util.ArrayList;
import java.util.List;

// Manages registered observers and sends notifications.
public class LibraryNotificationSystem implements LibrarySubject {

    private final List<LibraryObserver> observers = new ArrayList<>();

    // Registers an observer.
    @Override
    public void addObserver(LibraryObserver observer) {
        observers.add(observer);
    }

    // Removes an observer.
    @Override
    public void removeObserver(LibraryObserver observer) {
        observers.remove(observer);
    }

    // Sends a notification to all registered observers.
    @Override
    public void notifyObservers(String message) {
        for (LibraryObserver observer : observers) {
            observer.update(message);
        }
    }
}