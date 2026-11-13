package onlineCheckoutServiceApplication.payment;

import onlineCheckoutServiceApplication.domain.Card;
import onlineCheckoutServiceApplication.domain.PaymentResponse;

public sealed abstract class PaymentGateWay permits DebitCardPayment, CreditCardPayment, RewardsCardPayment{

    public abstract PaymentResponse makePayment(Card card, double finalAmount);

}
