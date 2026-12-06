public class AddToppingCommand implements Command {
    public static final int WHIPPED_CREAM = 1;
    public static final int OREO = 2;
    public static final int CARAMEL_SYRUP = 3;
    public static final int CHOCOLATE_SYRUP = 4;

    private final Order order;
    private final int topping;
    private Milkshake previous;

    public AddToppingCommand(Order order, int topping) {
        this.order = order;
        this.topping = topping;
    }

    private boolean isSauce() {
        return topping == CARAMEL_SYRUP || topping == CHOCOLATE_SYRUP;
    }

    @Override
    public void execute() {
        Milkshake shake = order.getMilkshake();
        // it was implemented because the sauces are limited, only one sauce per milkshake
        if (isSauce() && shake.hasSauce()) {
            throw new IllegalStateException("Your milkshake already has a sauce. Only one sauce is allowed");
        }
        previous = shake;
        if (topping == WHIPPED_CREAM) {
            shake = new WhippedCream(shake);
        } else if (topping == OREO) {
            shake = new Oreo(shake);
        } else if (topping == CARAMEL_SYRUP) {
            shake = new CaramelSyrup(shake);
        } else {
            shake = new ChocolateSyrup(shake);
        }
        order.setMilkshake(shake);
    }

    @Override
    public void undo() {
        order.setMilkshake(previous);
    }
}
