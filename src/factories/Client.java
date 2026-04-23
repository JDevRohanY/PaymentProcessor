package factories;

import factories.enums.PaymentTypes;
import factories.factory.PaymentFactory;
import factories.processors.PaymentProcessor;
import factories.provider.PaymentFactoryProvider;

public class Client {
    static void main() {
        PaymentFactory paymentFactory = PaymentFactoryProvider.getPaymentFactory(PaymentTypes.UPI);
        PaymentProcessor paymentProcessor = paymentFactory.getProcessor();
        paymentProcessor.processPayment(1200);

    }
}
