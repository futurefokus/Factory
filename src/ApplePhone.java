public class ApplePhone implements IPhone {
    private String model;
    private String color;
    private int storage;

    public ApplePhone() {
        this.model = "iPhone 15 Pro";
        this.color = "Blue Titanium";
        this.storage = 256;
    }

    @Override
    public void assemble() {
        System.out.println("Assembling Apple phone...");
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println("Storage: " + storage + " GB");
    }
}
