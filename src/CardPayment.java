public class CardPayment implements Payment {
    private int balance;

    public CardPayment(int startingBalance) {
        this.balance = startingBalance;
    }

    @Override
    public boolean pay(int amount) {
        if (balance < amount) {
            System.out.println("Card declined. Balance: " + balance + " so'm.");
            return false;
        }
        balance -= amount;
        System.out.println("Card accepted. Remaining balance: " + balance + " so'm.");
        return true;
    }

    @Override
    public String getName() {
        return "Card";
    }
}
