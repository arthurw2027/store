public class Book extends ReadingItem {
    private String title;

    public Book(String name, String location, int wordCount, String datePublished, String title) {
        super(name, location, wordCount, datePublished);
        this.title = title;
    }

    public String getTitle() { return title; }


    public String toString() {
        return "Book: " + getTitle() + " | " + super.toString();
    }
}