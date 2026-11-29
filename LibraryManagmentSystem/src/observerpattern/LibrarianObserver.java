package observerpattern;

import java.util.ArrayList;
import java.util.List;

// Records notifications for the librarian.
public class LibrarianObserver implements LibraryObserver {

    private final List<String> activityLog = new ArrayList<>();

    // Stores notifications in the activity log.
    @Override
    public void update(String message) {
        activityLog.add(message);
    }

    // Displays all recorded library activity.
    public void displayActivityLog() {
        System.out.println("===== Librarian Activity Log =====");

        for (String message : activityLog) {
            System.out.println(message);
        }
    }
}