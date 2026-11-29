# Factory Method Pattern Extension

Implemented by: Madalyn English

Original Pattern Developer: Jacoby

## Overview

The Factory Method design pattern was extended to support magazines as an additional type of library item. This extension demonstrates how new functionality can be added without modifying the original Factory Method classes.

## Implementation

Two new classes were created:

- Magazine - Extends the abstract LibraryItem class and overrides the getType() method to return "Magazine".
- MagazineCreator - Extends the abstract LibraryItemCreator class and overrides the createItem() method to create Magazine objects.

The Main class was updated to create a magazine and add it to the library archive.

## Integration with the Observer Pattern

When a magazine is added to the library archive, the existing notification system automatically notifies all registered library members. No changes to the Observer pattern implementation were required.

## Open/Closed Principle

This extension demonstrates the Open/Closed Principle because the existing Factory Method implementation was extended through new subclasses without modifying its original classes.

## Testing

The extension was tested using National Geographic with the item ID MG001.

The following functionality was successfully demonstrated:

- Creation of a Magazine object using MagazineCreator.
- Addition of the magazine to the library archive.
- Automatic notifications sent to registered library members.
- Correct display of the magazine in the library catalog.
- Continued functionality of the original library item types.
- Continued functionality of observer removal and item searching.
- Successful program execution with exit code 0.

## Conclusion

The Factory Method pattern was successfully extended to support a new library item type while preserving the existing implementation and functionality.