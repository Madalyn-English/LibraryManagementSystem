# Factory Method Design Pattern

Implemented by: Jacoby Harris

## Overview

The Factory Method design pattern is implemented in the Library Management System to create different types of library items, including books, audiobooks, and DVDs. Magazine support was later added by Madalyn English as an extension to the pattern.

This pattern separates object creation from the main application and allows new types of library items to be introduced without modifying existing creator classes.

## Class Descriptions

LibraryItem - An abstract class that defines the shared properties and methods of all library items, including their title, ID, availability, and item type.

Book - Extends the LibraryItem class and represents a book in the library archive.

Audiobook - Extends the LibraryItem class and represents an audiobook in the library archive.

DVD - Extends the LibraryItem class and represents a DVD in the library archive.

LibraryItemCreator - An abstract class that defines the createItem method used to create library items.

BookCreator - Extends the LibraryItemCreator class and creates Book objects.

AudiobookCreator - Extends the LibraryItemCreator class and creates Audiobook objects.

DVDCreator - Extends the LibraryItemCreator class and creates DVD objects.

Magazine - Extends the LibraryItem class and represents a magazine in the library archive. Added as an extension by Madalyn English.

MagazineCreator - Extends the LibraryItemCreator class and creates Magazine objects. Added as an extension by Madalyn English.

LibraryArchive - Stores, displays, and searches for library items created through the Factory Method pattern.

## UML Class Diagram

[Factory Method Pattern UML](FactoryPatternUML.png)

<a href="FactoryPatternUML.png"><img src="FactoryPatternUML.png" width="650" alt="Factory Method UML class diagram"></a>

## Integration with the Observer Pattern

The Factory Method pattern creates different types of library items that are added to the library archive. When these items are added, the Observer pattern automatically notifies registered library members and records notifications through the LibrarianObserver.

The Factory Method handles object creation, while the Observer pattern handles notifications. This allows both patterns to work together while maintaining separate responsibilities.

## Testing

The Factory Method pattern was tested through the Main class using four different library items: The Odyssey, Tower of the Swallow, National Geographic, and Man on Fire.

The following functionality was successfully demonstrated:

- Creating books, audiobooks, magazines, and DVDs through their respective creators.
- Assigning titles and IDs to library items.
- Adding created items to the library archive.
- Displaying all items stored in the archive.
- Successfully searching for a library item using its ID.
- Integrating item creation with the Observer notification system.
- Supporting a new library item type without modifying the original creator classes.


## Benefits

- Separates object creation from application logic.
- Reduces coupling between classes.
- Supports the addition of new library item types.
- Improves code reusability and maintainability.
- Supports the Open/Closed Principle.