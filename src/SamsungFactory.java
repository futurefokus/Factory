public class SamsungFactory implements IPhoneFactory {
    @Override
    public IPhone createPhone() {
        return new SamsungPhone();
    }
}
