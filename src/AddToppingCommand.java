import java.util.function.UnaryOperator;

public class AddToppingCommand implements Command {
    private final Order order;
    // wraps a milkshake in one topping, for example WhippedCream::new
    private final UnaryOperator<Milkshake> addTopping;
    private Milkshake previous;

    public AddToppingCommand(Order order, UnaryOperator<Milkshake> addTopping) {
        if (order == null || addTopping == null) {
            throw new IllegalArgumentException("Order and topping must not be null.");
        }
        this.order = order;
        this.addTopping = addTopping;
    }

    // the one-sauce rule is checked in SauceDecorator, which throws IllegalArgumentException,
    // so a rejected topping leaves the order unchanged
    @Override
    public void execute() {
        Milkshake shake = order.getMilkshake();
        Milkshake withTopping = addTopping.apply(shake);
        previous = shake;
        order.setMilkshake(withTopping);
    }

    @Override
    public void undo() {
        order.setMilkshake(previous);
    }
}
