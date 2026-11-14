package dates;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class NewDateTimeExample {

    public static void main(String[] args) {
        IO.println("Local Date : " + LocalDate.now());
        IO.println("Local Time : " + LocalTime.now());
        IO.println("Local Date And Time : " + LocalDateTime.now());
    }

}
