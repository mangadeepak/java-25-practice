import java.time.Duration;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

void main() {
    LocalTime localTime = LocalTime.of(7,20);
    LocalTime localTime1 = LocalTime.of(8,20);

    IO.println("Diff b/w two time: " +localTime.until(localTime1, ChronoUnit.MINUTES));

    Duration duration = Duration.between(localTime, localTime1);
    IO.println("Diff b/w two time in mins : " + duration.toMinutes());
    IO.println("Diff b/w two time in hrs : " + duration.toHours());

    IO.println("Duration in mins : " + Duration.ofHours(3).toMinutes());
    IO.println("Duration in mins : " + Duration.ofMinutes(3).toMinutes());
}