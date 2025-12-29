package quiz;
public class debtcardpayment implements payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Debit Card payment of $" + amount);
    }
}