public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Milkshake Bar!");

        Milkshake[] menu = {
                new ChocolateMilkshake(),
                new VanillaMilkshake(),
                new StrawberryMilkshake()
        };

        for (Milkshake shake : menu) {
            System.out.printf("%s - %d so'm%n", shake.getDescription(), shake.getPrice());
        }
    }
}
