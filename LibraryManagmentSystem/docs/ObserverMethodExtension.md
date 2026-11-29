# Observer Pattern Extension

Implemented by: Jacoby Harris

Original Pattern Developer: Madalyn English

## Overview

The Observer design pattern was extended in the Library Management System by introducing a LibrarianObserver class that records notifications whenever new items are added to the library archive.

Unlike the MemberObserver class, which immediately displays notifications to individual library members, the LibrarianObserver stores notifications in an activity log that can be reviewed later.

This extension provides additional functionality without modifying the original Observer pattern implementation.

## Class Descriptions

LibrarianObserver - Implements the existing LibraryObserver interface and maintains a list of notifications received from the library notification system.

LibraryObserver - The existing interface that defines the update method implemented by LibrarianObserver.

LibraryNotificationSystem - The existing notification system that manages registered observers and sends notifications when new library items are added.

## Implementation

The LibrarianObserver class uses an ArrayList to store notification messages received from the notification system.

The following methods were implemented:

- update(String message) - Receives a notification and adds it to the librarian's activity log.
- displayActivityLog() - Displays all notifications stored in the activity log.

The Main class was updated to create and register a LibrarianObserver using the existing notification system.

## Integration with the Factory Method Pattern

When a library item is created through the Factory Method pattern and added to the library archive, the Observer pattern sends a notification to all registered observers.

The LibrarianObserver receives these notifications and stores them in its activity log. This allows the librarian to maintain a record of newly added library materials regardless of their item type.

## Extensibility

The extension was implemented without modifying the following existing classes:

- LibraryObserver
- LibrarySubject
- LibraryNotificationSystem
- MemberObserver
- LibraryArchive

By implementing the existing LibraryObserver interface, the LibrarianObserver can be registered and used in the same way as other observers.

This demonstrates the Open/Closed Principle by introducing new functionality without modifying the original Observer pattern implementation.

## Testing

The LibrarianObserver extension was tested through the Main class alongside two registered library members.

The following functionality was successfully demonstrated:

- Registering the LibrarianObserver through the existing notification system.
- Receiving notifications when new library items are added.
- Storing multiple notifications in an activity log.
- Displaying the recorded activity log.
- Maintaining existing member notification functionality.
- Maintaining observer removal functionality.
- Maintaining existing library archive and search functionality.
- Integrating the extension with the Factory Method pattern.

The activity log successfully displayed notifications for The Odyssey, Tower of the Swallow, and National Geographic.



## Benefits

- Provides a record of newly added library materials.
- Extends the Observer pattern without modifying its original implementation.
- Maintains separation of responsibilities between observers.
- Demonstrates the Open/Closed Principle.
- Improves the flexibility and functionality of the notification system.