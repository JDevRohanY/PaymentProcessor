package factories.factory;

import factories.enums.PaymentTypes;
import factories.processors.PaymentProcessor;

public interface PaymentFactory {
    PaymentProcessor getProcessor();
}
