//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Welcome to the Milkshake Bar!");
//
//        MilkshakeCreator[] creators = {
//                new ChocolateCreator(),
//                new VanillaCreator(),
//                new StrawberryCreator()
//        };
//
//        for (MilkshakeCreator creator : creators) {
//            Milkshake shake = creator.prepareMilkshake();
//            System.out.printf("Price: %d so'm%n", shake.getPrice());
//        }
//
//        Milkshake order = new ChocolateCreator().prepareMilkshake();
//        order = new WhippedCream(order);
//        order = new Oreo(order);
//        order = new CaramelSyrup(order);
//        System.out.printf("%s - %d so'm%n", order.getDescription(), order.getPrice());
//    }
//}


public class Main {
    public static void main(String[] args) {
        new ConsoleMenu().start();
    }
}

