package factories.processors;

public class NetBankingProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Net Banking Processor");
    }
}
