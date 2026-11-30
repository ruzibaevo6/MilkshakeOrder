public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Milkshake Bar!");

        MilkshakeCreator[] creators = {
                new ChocolateCreator(),
                new VanillaCreator(),
                new StrawberryCreator()
        };

        for (MilkshakeCreator creator : creators) {
            Milkshake shake = creator.prepareMilkshake();
            System.out.printf("Price: %d so'm%n", shake.getPrice());
        }
    }
}
