public class Magazine extends ReadingItem {
    private String coverStory;

    public Magazine(String name, String location, int wordCount, String datePublished, String coverStory) {
        super(name, location, wordCount, datePublished);
        this.coverStory = coverStory;
    }


    public String toString() {
        return "Magazine (Cover Story: " + coverStory + ") | " + super.toString();
    }
}