import java.time.LocalTime;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;

void main() {
    LocalTime localTime = LocalTime.now();

    IO.println("Local Time : " + localTime);

    IO.println("Local Time as 23 hrs, 33 mins: "+ LocalTime.of(23,33));
    IO.println("Local Time as 23 hrs, 33 mins, 33 sec: "+ LocalTime.of(23,33, 33));

    IO.println("Hours from local time : " + localTime.getHour());
    IO.println("Minutes from local time : " + localTime.getMinute());
    IO.println("Seconds from local time : " + localTime.getSecond());
    IO.println("Nano Seconds from local time : " + localTime.getNano());

    IO.println("Hours from local time with ChronoField : " + localTime.get(ChronoField.HOUR_OF_DAY));
    IO.println("Minutes from local time with ChronoField : " + localTime.get(ChronoField.MINUTE_OF_HOUR));

    IO.println("Convert local time into seconds : " + localTime.toSecondOfDay());

    IO.println("Add hours in local time : " + localTime.plusHours(1));
    IO.println("Add hours in local time using Chrono Unit : " + localTime.plus(1, ChronoUnit.HOURS));
    IO.println("Minus minutes in local time : " + localTime.minusMinutes(5));

    IO.println("Local time with Mdnight : " + localTime.with(LocalTime.MIDNIGHT));
    IO.println("Local time with hours : " + localTime.withHour(10));
}