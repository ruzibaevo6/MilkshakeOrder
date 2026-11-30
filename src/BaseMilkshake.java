// Shared data and behaviour of all plain milkshake flavours
public abstract class BaseMilkshake implements Milkshake {
    private final String name;
    private final int basePrice;

    protected BaseMilkshake(String name, int basePrice) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Price must be positive.");
        }
        this.name = name;
        this.basePrice = basePrice;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public int getPrice() {
        return basePrice;
    }

    // A plain milkshake has no sauce
    @Override
    public boolean hasSauce() {
        return false;
    }
}
