## Observer Design Pattern

## Overview

The Observer design pattern is implemented in the Library Management System to automatically notify registered library members when new items are added to the library archive.

This pattern allows library members to subscribe to and unsubscribe from notifications without tightly coupling the library archive to individual members.

## Class Descriptions

LibrarySubject - An interface that defines the methods for registering, removing, and notifying observers.

LibraryObserver - An interface that defines the update method used to receive notifications.

LibraryNotificationSystem - Implements the LibrarySubject interface and maintains a list of registered observers. It manages subscriptions and sends notifications to all registered observers.

MemberObserver - Implements the LibraryObserver interface and represents an individual library member who receives notifications.

LibraryArchive - Manages the library catalog and integrates the notification system. When a new library item is added, the notification system automatically informs all registered observers.

## UML Class Diagram

![Observer Pattern UML](ObserverPatternUML.drawio.png)

## Integration with the Factory Method Pattern 

The Factory Method pattern creates different types of library items, including books, audiobooks, and DVDs. When these items are added to the library archive, the Observer pattern automatically notifies registered library members.

## Testing

The Observer pattern was tested through the Main class using two library members Madalyn and Jacoby.

The following functionality was successfully demonstrated:

- Registering multiple observers.
- Automatically notifying observers when new library items are added.
- Removing an observer from the notification system.
- Ensuring removed observers no longer receive notifications.
- Maintaining existing library catalog and search functionality.

The program executed successfully with an exit code of 0.

## Benefits

- Reduces coupling between the library archive and its members.
- Supports dynamic subscription and unsubscription.
- Automates notifications.
- Improves maintainability and flexibility.