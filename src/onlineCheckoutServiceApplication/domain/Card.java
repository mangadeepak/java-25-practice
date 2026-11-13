package onlineCheckoutServiceApplication.domain;

/**
 * Card
 */
public record Card(String name, String cardNumber, String verificationCode, String expirtyDate, CardType cardType) {

}
