package factories.processors;

public class DebitCardProcessor implements PaymentProcessor{
    @Override
    public void processPayment(double amount) {
        System.out.println("Debit Card Processor");
    }
}
