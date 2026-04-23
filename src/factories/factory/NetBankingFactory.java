package factories.factory;

import factories.enums.PaymentTypes;
import factories.processors.NetBankingProcessor;
import factories.processors.PaymentProcessor;

public class NetBankingFactory implements PaymentFactory{
    @Override
    public PaymentProcessor getProcessor() {
        return new NetBankingProcessor();
    }
}
