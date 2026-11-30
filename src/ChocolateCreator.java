public class ChocolateCreator extends MilkshakeCreator {
    @Override
    protected Milkshake createMilkshake() {
        return new ChocolateMilkshake();
    }
}
