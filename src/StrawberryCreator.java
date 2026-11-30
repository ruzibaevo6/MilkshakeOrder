public class StrawberryCreator extends MilkshakeCreator {
    @Override
    protected Milkshake createMilkshake() {
        return new StrawberryMilkshake();
    }
}
