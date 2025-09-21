public class SamsungPhone implements IPhone {
    private String model;
    private String color;
    private int storage;

    public SamsungPhone() {
        this.model = "Galaxy S24 Ultra";
        this.color = "Phantom Black";
        this.storage = 512;
    }

    @Override
    public void assemble() {
        System.out.println("Assembling Samsung phone...");
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println("Storage: " + storage + " GB");
    }
}
