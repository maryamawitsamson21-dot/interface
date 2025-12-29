package quiz;
public class telebirr implements payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Telebirr payment of $" + amount);
    }
    
}
