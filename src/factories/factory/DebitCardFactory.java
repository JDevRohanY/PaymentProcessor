package factories.factory;

import factories.enums.PaymentTypes;
import factories.processors.DebitCardProcessor;
import factories.processors.PaymentProcessor;

public class DebitCardFactory implements PaymentFactory {
    @Override
    public PaymentProcessor getProcessor() {
        return new DebitCardProcessor();
    }
}
