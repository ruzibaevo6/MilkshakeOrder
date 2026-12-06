public class CashPayment implements Payment {
    private final int cashGiven;

    public CashPayment(int cashGiven) {
        this.cashGiven = cashGiven;
    }

    @Override
    public boolean pay(int amount) {
        if (cashGiven < amount) {
            System.out.println("Not enough cash. You need " + (amount - cashGiven) + " so'm more.");
            return false;
        }
        System.out.println("Cash accepted. Your change: " + (cashGiven - amount) + " so'm.");
        return true;
    }

    @Override
    public String getName() {
        return "Cash";
    }
}
