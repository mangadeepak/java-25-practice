import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoField;

void main() {
    LocalDateTime now = LocalDateTime.now();
    IO.println("Current Date and time is : " + now);

    IO.println("LocalDateTime using of method : " + LocalDateTime.of(2026, 11, 14, 18, 28, 43));
    IO.println("LocalDateTime using of LocalDate and LocalTime : " + LocalDateTime.of(LocalDate.now(), LocalTime.now()));

    IO.println("Get hour: " + now.getHour());
    IO.println("Get day: " + now.getDayOfMonth());
    IO.println("Get day with temporal : " + now.get(ChronoField.DAY_OF_MONTH));

    IO.println("Add 2 hours : " + now.plusHours(2));

    IO.println("Converting local date and local time to localdateAndTime ");
    IO.println(LocalDate.of(2026,11,14).atTime(18, 38, 10));
    IO.println(LocalTime.of(18, 38, 10).atDate(LocalDate.now()));

    IO.println("Converting localdateAndTime to local Date local time");
    IO.println("local date from localdatetime : " + now.toLocalDate());
    IO.println("local time from localdatetime : " + now.toLocalTime());
    
}