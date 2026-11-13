import onlineCheckoutServiceApplication.domain.Card;
import onlineCheckoutServiceApplication.domain.CardType;
import onlineCheckoutServiceApplication.domain.OrderDetails;
import onlineCheckoutServiceApplication.payment.PaymentService;
import onlineCheckoutServiceApplication.service.CheckoutService;

void main() {
    var debitCard = new Card("ABC", "1234 5678 9012", "007", "2026-11-30", CardType.DEBIT);
    var orderDetails = new OrderDetails("1121221", debitCard, 515.12);

    new CheckoutService(new PaymentService()).checkoutOrder(orderDetails);
}