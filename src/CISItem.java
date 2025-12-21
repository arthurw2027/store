public class CISItem {
    private String name;
    private String location;

    public CISItem(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String toString() {
        return name + " located at " + location;
    }
}

