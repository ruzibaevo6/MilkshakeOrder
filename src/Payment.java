public interface Payment {
    // it is just going to return true if the payment is accepted
    boolean pay(int amount);

    String getName();
}
