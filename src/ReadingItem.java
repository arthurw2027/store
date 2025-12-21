public class ReadingItem extends CISItem {
    private int wordCount;
    private String datePublished;

    public ReadingItem(String name, String location, int wordCount, String datePublished) {
        super(name, location);
        this.wordCount = wordCount;
        this.datePublished = datePublished;
    }

    public int getWordCount() { return wordCount; }
    public String getDatePublished() { return datePublished; }


    public String toString() {
        return super.toString() + " | Words: " + wordCount + " | Published: " + datePublished;
    }
}