public class Order {
    private Milkshake milkshake;

    public Milkshake getMilkshake() {
        return milkshake;
    }

    public void setMilkshake(Milkshake milkshake) {
        if (milkshake == null) {
            throw new IllegalArgumentException("The milkshake must not be null.");
        }
        this.milkshake = milkshake;
    }

    public boolean hasMilkshake() {
        return milkshake != null;
    }

    public String getDescription() {
        if (milkshake == null) {
            return "No milkshake chosen yet";
        }
        return milkshake.getDescription();
    }

    public int getTotalPrice() {
        if (milkshake == null) {
            return 0;
        }
        return milkshake.getPrice();
    }
}
