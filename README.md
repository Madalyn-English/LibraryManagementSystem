# Library Management System

## CSC 285 – Final Group Project

### Team Members

- Madalyn English
- Jacoby Harris

## Project Overview

The Library Management System is a Java application designed to manage different types of library materials, including books, audiobooks, DVDs, and magazines.

The application allows library items to be created, stored, displayed, and searched by their unique item IDs. It also provides a notification system that automatically informs registered library members when new materials are added to the library archive.

The purpose of this project is to demonstrate how object-oriented design principles and Gang of Four (GoF) design patterns can be used together to create a flexible, maintainable, and extensible software application.

## Application Features

- Create different types of library items.
- Add library items to the library archive.
- Display all items in the library archive.
- Search for library items by their unique IDs.
- Register library members for notifications.
- Automatically notify registered members when new items are added.
- Remove members from the notification system.
- Support additional library item types without modifying existing pattern implementations.

## Design Patterns

### Factory Method Pattern

Implemented by: Jacoby

The Factory Method pattern is responsible for creating different types of library items without requiring the application to directly instantiate each concrete item class.

The abstract LibraryItemCreator class defines the createItem() method, which is implemented by concrete creator subclasses.

The original implementation supports books, audiobooks, and DVDs.

### Observer Pattern

Implemented by: Madalyn English

The Observer pattern provides an automatic notification system for registered library members.

When a new item is added to the library archive, the LibraryNotificationSystem notifies all registered observers. Members can subscribe to or unsubscribe from notifications without modifying the library archive.

The Observer pattern consists of the following components:

- LibrarySubject
- LibraryObserver
- LibraryNotificationSystem
- MemberObserver

Additional documentation and the individual UML class diagram are available in [Observer Pattern Documentation](LibraryManagmentSystem/docs/ObserverPattern.md).

## Design Pattern Extensions

### Factory Method Extension

Implemented by: Madalyn English

The Factory Method pattern was extended to support magazines as an additional type of library material.

Two new classes were created:

- Magazine
- MagazineCreator

The extension was implemented without modifying the original Factory Method classes. The new classes work with the existing library archive and Observer notification system.

Additional documentation is available in [Factory Method Extension Documentation](LibraryManagmentSystem/docs/FactoryMethodExtension.md).

### Observer Pattern Extension

Assigned to: Jacoby

Documentation will be added following implementation and testing of the Observer pattern extension.

## Object-Oriented Design Principles

### Program to an Interface, Not an Implementation

The application uses interfaces and abstract classes to define common behavior. This allows components to interact without depending directly on specific implementations.

### Favor Composition Over Inheritance

The LibraryArchive contains a LibraryNotificationSystem object rather than inheriting notification functionality. This separates library management from notification responsibilities.

### Open/Closed Principle

The application is designed to support new functionality without requiring modifications to existing pattern implementations.

The addition of Magazine and MagazineCreator demonstrates this principle by extending the Factory Method pattern through new classes.

The Observer pattern also supports extensibility by allowing new observer implementations to be created using the LibraryObserver interface.

## Project Structure

```text
LibraryManagmentSystem/
├── docs/
│   ├── FactoryMethodExtension.md
│   ├── ObserverPattern.md
│   └── ObserverPatternUML.drawio.png
└── src/
    ├── factorypattern/
    │   ├── AudiobookCreator.java
    │   ├── BookCreator.java
    │   ├── DVDCreator.java
    │   ├── LibraryItemCreator.java
    │   └── MagazineCreator.java
    ├── library/
    │   └── LibraryArchive.java
    ├── libraryitems/
    │   ├── Audiobook.java
    │   ├── Book.java
    │   ├── DVD.java
    │   ├── LibraryItem.java
    │   └── Magazine.java
    ├── observerpattern/
    │   ├── LibraryNotificationSystem.java
    │   ├── LibraryObserver.java
    │   ├── LibrarySubject.java
    │   └── MemberObserver.java
    └── Main.java
```

## UML Class Diagrams

### Observer Pattern UML

![Observer Pattern UML](LibraryManagmentSystem/docs/ObserverPatternUML.drawio.png)

### Factory Method Pattern UML

Pending addition.

### Overall System UML

Pending addition.

## Development Environment

- Programming Language: Java
- IDE: IntelliJ IDEA
- Version Control: Git
- Repository Hosting: GitHub
- UML Diagram Tool: Draw.io

## Running the Application

1. Clone or download the GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Configure the Java SDK if necessary.
4. Navigate to Main.java in the src directory.
5. Run the Main class.
6. View the application output in the console.

## Testing

The application was tested using the following sample library items:

| Item Type | Title | Item ID |
|---|---|---|
| Book | The Odyssey | G933K |
| Audiobook | Tower of the Swallow | AB001 |
| Magazine | National Geographic | MG001 |
| DVD | Man on Fire | DW2004 |

The following functionality was successfully demonstrated:

- Creation of all four library item types.
- Addition of items to the library archive.
- Registration of library members.
- Automatic notification of registered members.
- Removal of a registered observer.
- Prevention of further notifications to the removed observer.
- Display of all library items.
- Successful item search by ID.
- Integration of the Factory Method and Observer patterns.
- Successful execution with exit code 0.

## Team Collaboration

GitHub was used to manage individual contributions, feature branches, commits, and pull requests.

Team members were responsible for implementing their assigned design patterns and extending functionality developed by another team member.

This approach demonstrates how object-oriented design supports independent development while allowing multiple components to work together within a single application.

## Conclusion

The Library Management System demonstrates how the Factory Method and Observer design patterns can be integrated into a single application.

By using abstraction, interfaces, composition, and extensible class structures, the application allows new functionality to be introduced without requiring substantial changes to existing implementations.

The project demonstrates the importance of object-oriented design principles in collaborative software development.
