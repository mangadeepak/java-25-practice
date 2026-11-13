package onlineCheckoutServiceApplication.service;

import onlineCheckoutServiceApplication.domain.CheckOutStatus;
import onlineCheckoutServiceApplication.domain.OrderDetails;
import onlineCheckoutServiceApplication.domain.PaymentResponse;
import onlineCheckoutServiceApplication.payment.PaymentService;

public class CheckoutService {

    private final PaymentService paymentService;

    public CheckoutService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public CheckOutStatus checkoutOrder(OrderDetails orderDetails) {
        IO.println("========= Executing CheckoutService.checkoutOrder() ===========");
        var paymentResponse = paymentService.makePayment(orderDetails);
        IO.println("========= Returning CheckoutService.checkoutOrder() ===========");
        if(PaymentResponse.SUCCESS.equals(paymentResponse)) {
            return CheckOutStatus.SUCCESS;
        }
        return CheckOutStatus.FAILURE;
    }

}
