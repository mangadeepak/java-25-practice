package onlineCheckoutServiceApplication.payment;

import onlineCheckoutServiceApplication.domain.Card;
import onlineCheckoutServiceApplication.domain.PaymentResponse;

/**
 * CreditCardPayment
 */
public final class CreditCardPayment extends PaymentGateWay {

    @Override
    public PaymentResponse makePayment(Card card, double finalAmount) {
        System.out.printf("Acquired %s payment for the amount Rs %.2f\n", card.cardType().name(), finalAmount);
        System.out.println("Payment successful.");
        return PaymentResponse.SUCCESS;
    }

}
