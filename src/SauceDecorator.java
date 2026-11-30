// Sauces are mutually exclusive: a milkshake can have only one
public abstract class SauceDecorator extends ToppingDecorator {
    protected SauceDecorator(Milkshake milkshake, String sauceName, int saucePrice) {
        super(milkshake, sauceName, saucePrice);
        if (milkshake.hasSauce()) {
            throw new IllegalArgumentException("A milkshake can have only one sauce.");
        }
    }

    @Override
    public boolean hasSauce() {
        return true;
    }
}
