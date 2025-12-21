public class Arduino extends CISItem {
    private String version;

    public Arduino(String name, String location, String version) {
        super(name, location);
        this.version = version;
    }

    public String toString() {
        return "Arduino: " + version + " | " + super.toString();
    }
}