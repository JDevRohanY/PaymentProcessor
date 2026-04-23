package factories.factory;

import factories.enums.PaymentTypes;
import factories.processors.CreditCardProcessor;
import factories.processors.PaymentProcessor;

public class CreditCardFactory implements PaymentFactory {

    @Override
    public PaymentProcessor getProcessor() {
        return new CreditCardProcessor();
    }
}
