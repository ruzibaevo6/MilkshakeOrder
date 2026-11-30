public class VanillaCreator extends MilkshakeCreator {
    @Override
    protected Milkshake createMilkshake() {
        return new VanillaMilkshake();
    }
}
