package factorypattern;

import libraryitems.LibraryItem;
import libraryitems.Magazine;

// Responsible for creating Magazine objects.
public class MagazineCreator extends LibraryItemCreator {

    @Override
    public LibraryItem createItem(String title, String itemId) {
        return new Magazine(title, itemId);
    }
}