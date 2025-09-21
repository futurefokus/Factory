public class AppleFactory implements IPhoneFactory {
    @Override
    public IPhone createPhone() {
        return new ApplePhone();
    }
}
