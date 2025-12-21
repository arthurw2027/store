import java.util.ArrayList;

public class Store {
    private ArrayList<CISItem> cisItems = new ArrayList<>();

    public void addBook(Book book) { cisItems.add(book); }
    public void addPhone(Phone phone) { cisItems.add(phone); }
    public void addMagazine(Magazine magazine) { cisItems.add(magazine); }
    public void addArduino(Arduino arduino) { cisItems.add(arduino); }

    public void addItem(CISItem item) { cisItems.add(item); }

    // Update all phones' location
    public void updatePhonesLocation(String location) {
        for (CISItem item : cisItems) {
            if (item instanceof Phone) {
                item.setLocation(location);
            }
        }
    }

    // Return all phones
    public ArrayList<Phone> getAllPhones() {
        ArrayList<Phone> phones = new ArrayList<>();
        for (CISItem item : cisItems) {
            if (item instanceof Phone) {
                phones.add((Phone) item);
            }
        }
        return phones;
    }

    // Return all of a specific type (book, phone, magazine, etc.)
    public ArrayList<CISItem> getItems(String itemType) {
        ArrayList<CISItem> result = new ArrayList<>();
        for (CISItem item : cisItems) {
            if (itemType.equalsIgnoreCase("book") && item instanceof Book) result.add(item);
            else if (itemType.equalsIgnoreCase("phone") && item instanceof Phone) result.add(item);
            else if (itemType.equalsIgnoreCase("magazine") && item instanceof Magazine) result.add(item);
            else if (itemType.equalsIgnoreCase("arduino") && item instanceof Arduino) result.add(item);
        }
        return result;
    }

    // Generic updater
    public void updateItems(String itemType, String property, String value) {
        for (CISItem item : getItems(itemType)) {
            if (property.equalsIgnoreCase("location")) {
                item.setLocation(value);
            }
        }
    }

    // Display all
    public void showAllInfo() {
        for (CISItem item : cisItems) {
            System.out.println(item.toString());
        }
    }
}