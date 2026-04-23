package factories.provider;

import factories.enums.PaymentTypes;
import factories.factory.*;

public class PaymentFactoryProvider {
    public static PaymentFactory getPaymentFactory(PaymentTypes paymentTypes){
        if(paymentTypes.equals(PaymentTypes.UPI)){
            return new UpiFactory();
        }else if (paymentTypes.equals(PaymentTypes.NET_BANKING)){
            return new NetBankingFactory();
        }else if(paymentTypes.equals(PaymentTypes.DEBIT_CARD)){
            return new DebitCardFactory();
        }else if(paymentTypes.equals(PaymentTypes.CREDIT_CARD)){
            return new CreditCardFactory();
        }
        return null;
    }
}
