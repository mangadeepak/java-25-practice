import java.time.Month;

import enhansedswitch.domain.CustomerMessage;
import enhansedswitch.domain.Feedback;
import enhansedswitch.domain.Message;
import enhansedswitch.domain.SupportRequest;


private int getDaysV2(Month month, int year) {
    return switch (month){
        case SEPTEMBER, APRIL, JUNE, NOVEMBER -> 30;
        case FEBRUARY -> Year.isLeap(year) ? 29 : 28;
        default -> 31;
    };
}


private int getDaysV3(Month month, int year) {
    int days = 0;
     switch (month){
        case SEPTEMBER, APRIL, JUNE, NOVEMBER : days = 30;
        case FEBRUARY : days = (Year.isLeap(year) ? 29 : 28);
        default : days = 31;
    }
    return days;
}

private int getDaysV4(Month month, int year) {
    return switch (month){
        case SEPTEMBER, APRIL, JUNE, NOVEMBER -> 30;
        case FEBRUARY -> {
            System.out.printf("The year %d is leap year %s", year, Year.isLeap(year)).println();
            yield Year.isLeap(year) ? 29 : 28;
        }
        default -> 31;
    };
}

private String getCustomerMessageDetails(CustomerMessage customerMessage) {
    return switch (customerMessage){
        case Message(String text) -> "Type: %s, Text: %s".formatted("Message", text);
        case Feedback(int rating, String description) -> "Type: %s, Rating: %d*, Description: %s".formatted("Feedback", rating, description);
    };
}


private String getSupportRequestDetails(SupportRequest supportRequest) {
    return switch (supportRequest){
        case SupportRequest(String user, Message (String text)) -> "SupportRequest from User '%s' :::: Type: %s, Text: %s".formatted(user,"Message", text);
        case SupportRequest(String user, Feedback(int rating, String description)) -> "SupportRequest from User '%s' :::: Type: %s, Rating: %d*, Description: %s".formatted(user, "Feedback", rating, description);
    };
}

void main() {

    IO.println("Number of days : " +getDaysV2(Month.AUGUST, 2026));
    IO.println("Number of days : " +getDaysV3(Month.AUGUST, 2026));
    IO.println("Number of days : " +getDaysV4(Month.FEBRUARY, 2026));
    IO.println("CustomerMessage: " + getCustomerMessageDetails(new Feedback(5, "Hello World!!!")));
    IO.println("CustomerMessage: " + getCustomerMessageDetails(new Message("Hello World!!!")));
    IO.println("SupportRequest: " + getSupportRequestDetails(new SupportRequest("Anonymous", new Message("Hello World!!!"))));
    IO.println("SupportRequest: " + getSupportRequestDetails(new SupportRequest("Anonymous", new Feedback(5, "Hello World!!!"))));
}
