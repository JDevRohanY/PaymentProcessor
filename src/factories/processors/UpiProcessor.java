package factories.processors;

public class UpiProcessor implements PaymentProcessor {

    @Override
    public void processPayment(double amount) {
        System.out.println("UPI Processor");
    }
}
