package factories.factory;

import factories.enums.PaymentTypes;
import factories.processors.PaymentProcessor;
import factories.processors.UpiProcessor;

public class UpiFactory implements PaymentFactory {
    @Override
    public PaymentProcessor getProcessor() {
        return new UpiProcessor();
    }
}
