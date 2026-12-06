import java.util.Scanner;
import java.util.function.UnaryOperator;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final CardPayment demoCard = new CardPayment(100000);

    public void start() {
        System.out.println("Welcome to the Milkshake Shop!");
        boolean again = true;
        while (again) {
            runOneOrder();
            again = askYesNo("Start another order?");
        }
        System.out.println("Thank you. Goodbye!");
    }

    private void runOneOrder() {
        Order order = new Order();
        CommandHistory history = new CommandHistory();

        chooseFlavour(order);
        if (!order.hasMilkshake()) {
            return;
        }
        showOrder(order);
        chooseToppings(order, history);

        if (askYesNo("Pay for this order?")) {
            if (payForOrder(order)) {
                System.out.println("Your order has been placed. Enjoy your milkshake!");
            } else {
                System.out.println("Your order has been cancelled.");
            }
        } else {
            System.out.println("Your order has been cancelled.");
        }
    }

    private void chooseFlavour(Order order) {
        System.out.println();
        System.out.println("Choose a flavour:");
        System.out.println("1. Chocolate");
        System.out.println("2. Vanilla");
        System.out.println("3. Strawberry");
        System.out.println("0. Cancel");
        int choice = readNumber("Your choice: ", 0, 3);
        MilkshakeCreator creator;
        if (choice == 1) {
            creator = new ChocolateCreator();
        } else if (choice == 2) {
            creator = new VanillaCreator();
        } else if (choice == 3) {
            creator = new StrawberryCreator();
        } else {
            System.out.println("Your order has been cancelled.");
            return;
        }
        order.setMilkshake(creator.prepareMilkshake());
    }

    private void chooseToppings(Order order, CommandHistory history) {
        boolean finished = false;
        while (!finished) {
            System.out.println();
            System.out.println("Toppings:");
            System.out.println("1. Whipped cream");
            System.out.println("2. Oreo");
            System.out.println("3. Caramel syrup (sauce)");
            System.out.println("4. Chocolate syrup (sauce)");
            System.out.println("5. Undo the last topping");
            System.out.println("0. Finish");
            int choice = readNumber("Your choice: ", 0, 5);
            if (choice == 0) {
                finished = true;
            } else if (choice == 5) {
                if (history.undoLast()) {
                    System.out.println("The last topping has been removed.");
                } else {
                    System.out.println("There is nothing to undo.");
                }
                showOrder(order);
            } else {
                UnaryOperator<Milkshake> topping = switch (choice) {
                    case 1 -> WhippedCream::new;
                    case 2 -> Oreo::new;
                    case 3 -> CaramelSyrup::new;
                    default -> ChocolateSyrup::new; // choice 4, readNumber allows only 0-5
                };
                try {
                    history.run(new AddToppingCommand(order, topping));
                } catch (IllegalArgumentException e) {
                    // thrown by SauceDecorator when the milkshake already has a sauce
                    System.out.println(e.getMessage());
                }
                showOrder(order);
            }
        }
    }

    private boolean payForOrder(Order order) {
        int total = order.getTotalPrice();
        while (true) {
            System.out.println();
            System.out.println("Total to pay: " + total + " so'm");
            System.out.println("1. Cash");
            System.out.println("2. Card (demo)");
            System.out.println("0. Cancel the order");
            int choice = readNumber("Your choice: ", 0, 2);
            if (choice == 0) {
                return false;
            }
            Payment payment;
            if (choice == 1) {
                int cash = readNumber("How much cash do you give (so'm)? ", 0, 10000000);
                payment = new CashPayment(cash);
            } else {
                payment = demoCard;
            }
            if (payment.pay(total)) {
                System.out.println("Paid by " + payment.getName().toLowerCase() + ".");
                return true;
            }
            System.out.println("Please try again or choose another payment method.");
        }
    }

    private void showOrder(Order order) {
        System.out.println("Your milkshake: " + order.getDescription());
        System.out.println("Price: " + order.getTotalPrice() + " so'm");
    }

    // it keeps asking until the customer types a whole number between min and max
    private int readNumber(String question, int min, int max) {
        while (true) {
            System.out.print(question);
            if (!scanner.hasNextLine()) {
                return min;
            }
            String line = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(line);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {

            }
            System.out.println("Please type a number from " + min + " to " + max + ".");
        }
    }

    private boolean askYesNo(String question) {
        while (true) {
            System.out.print(question + " (y/n): ");
            if (!scanner.hasNextLine()) {
                return false;
            }
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.equals("y")) {
                return true;
            }
            if (line.equals("n")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }
}
