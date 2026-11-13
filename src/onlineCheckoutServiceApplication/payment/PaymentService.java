package onlineCheckoutServiceApplication.payment;

import onlineCheckoutServiceApplication.domain.OrderDetails;
import onlineCheckoutServiceApplication.domain.PaymentResponse;

public class PaymentService {

    public PaymentResponse makePayment(OrderDetails orderDetails) {
        IO.println("========= Executing PaymentService.makePayment() ===========");
        var paymentGateway = PaymentFactory.paymentGateway(orderDetails.card().cardType());
        var paymentResponse = paymentGateway.makePayment(orderDetails.card(), orderDetails.finalAmount());
        IO.println("========= Returning PaymentService.makePayment() ===========");
        return paymentResponse;
    }

}
