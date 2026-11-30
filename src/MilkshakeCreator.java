// Factory Method: each subclass decides which flavour to create
public abstract class MilkshakeCreator {
    protected abstract Milkshake createMilkshake();

    // Works with the abstract type, without knowing the actual flavour
    public Milkshake prepareMilkshake() {
        Milkshake milkshake = createMilkshake();
        System.out.println("You selected: " + milkshake.getDescription() + ".");
        return milkshake;
    }
}
