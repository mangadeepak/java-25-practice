package dates;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FormattingLocalDateExample {

    public static void parseLocalDate() {
        String date = "2026|11|20";
        LocalDate localDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy|MM|dd"));
        System.out.println(localDate);
    }

    public static void formatLocalDate() {

        LocalDate localDate = LocalDate.now();
        System.out.println(localDate.format(DateTimeFormatter.ofPattern("yyyy|MM|dd")));

    }

    public static void main(String[] args) {
        FormattingLocalDateExample.parseLocalDate();
        FormattingLocalDateExample.formatLocalDate();
    }

}
