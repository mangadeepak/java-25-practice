package onlineCheckoutServiceApplication.payment;

import onlineCheckoutServiceApplication.domain.CardType;

public class PaymentFactory {
    private final static CreditCardPayment creditCardPayment = new CreditCardPayment();
    private final static DebitCardPayment debitCardPayment = new DebitCardPayment();
    private final static RewardsCardPayment rewardsCardPayment = new RewardsCardPayment();

    public static PaymentGateWay paymentGateway(CardType cardType) {
        return switch (cardType) {
            case DEBIT -> debitCardPayment;
            case CREDIT -> creditCardPayment;
            case REWARDS -> rewardsCardPayment;
            case null -> throw new IllegalArgumentException("Unknow payment mode selected");
        };
    }

}
