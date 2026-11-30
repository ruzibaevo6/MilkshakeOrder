// Decorator: a topping is a milkshake that wraps another milkshake
public abstract class ToppingDecorator implements Milkshake {
    private final Milkshake milkshake;
    private final String toppingName;
    private final int toppingPrice;

    protected ToppingDecorator(Milkshake milkshake, String toppingName, int toppingPrice) {
        if (milkshake == null) {
            throw new IllegalArgumentException("Milkshake cannot be null.");
        }
        if (toppingName == null || toppingName.isBlank()) {
            throw new IllegalArgumentException("Topping name cannot be empty.");
        }
        if (toppingPrice <= 0) {
            throw new IllegalArgumentException("Topping price must be positive.");
        }
        this.milkshake = milkshake;
        this.toppingName = toppingName;
        this.toppingPrice = toppingPrice;
    }

    // Asks the wrapped milkshake first, then adds this topping
    @Override
    public String getDescription() {
        return milkshake.getDescription() + " + " + toppingName;
    }

    @Override
    public int getPrice() {
        return milkshake.getPrice() + toppingPrice;
    }

    // An ordinary topping does not change whether there is a sauce
    @Override
    public boolean hasSauce() {
        return milkshake.hasSauce();
    }
}
