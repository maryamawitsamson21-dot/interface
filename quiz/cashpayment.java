package quiz;
public class cashpayment implements payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Cash payment of $" + amount);
    }
}