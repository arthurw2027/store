public class Phone extends CISItem {
    private String model;

    public Phone(String name, String location, String model) {
        super(name, location);
        this.model = model;
    }

    public String getModel() { return model; }

    @Override
    public String toString() {
        return "Phone: " + model + " | " + super.toString();
    }
}