public class Main {
    public static void main(String[] args) {
        IPhoneFactory appleFactory = new AppleFactory();
        IPhone apple = appleFactory.createPhone();
        apple.assemble();

        System.out.println();

        IPhoneFactory samsungFactory = new SamsungFactory();
        IPhone samsung = samsungFactory.createPhone();
        samsung.assemble();
    }
}
