package libraryitems;

// Represents a magazine in the library catalog.
public class Magazine extends LibraryItem {

    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public String getType() {
        return "Magazine";
    }
}