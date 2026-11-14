import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

void main() {
    LocalDate localDate = LocalDate.now();
    IO.println("Local Date: "+ localDate);

    IO.println(LocalDate.of(2017, 01, 01));
    IO.println(LocalDate.ofYearDay(2017, 32));

    IO.println("Month from local date: " + localDate.getMonth());
    IO.println("Month from local date: " + localDate.getMonthValue());
    IO.println("Day of the week: " + localDate.getDayOfWeek());
    IO.println("Day of the year: " + localDate.getDayOfYear());

    IO.println("Day of month using get: " + localDate.get(ChronoField.DAY_OF_MONTH));

    IO.println("Increment date by 2 days: " + localDate.plusDays(2));
    IO.println("Increment date by 2 months: " + localDate.plusMonths(2));
    IO.println("Decrease date by 2 days: " + localDate.minusDays(2));

    IO.println("Local date with year as 2019: " + localDate.withYear(2019));
    IO.println("Local date with year as 2019 by ChronoField: " + localDate.with(ChronoField.YEAR, 2019));

    IO.println("First Day of next month with Temporal Adjuster: " + localDate.with(TemporalAdjusters.firstDayOfNextMonth()));
    IO.println("Decrease date by 2 days using ChronoUnit: " + localDate.minus(2, ChronoUnit.DAYS));

    IO.println("Is current year a leap year? : " + localDate.isLeapYear());
    IO.println("Is next year a leap year : " + localDate.plusYears(1).isLeapYear());
    IO.println("Is next to next year a leap year : " + localDate.plusYears(2).isLeapYear());
    IO.println("Is 2020 a leap year : " + LocalDate.ofYearDay(2020, 1).isLeapYear());

    IO.println("Is current date is equal to  2020-01-01 :" + localDate.isEqual(LocalDate.ofYearDay(2020, 01)));
    IO.println("Is current date is before 2020-01-01 :" + localDate.isBefore(LocalDate.ofYearDay(2020, 01)));
    IO.println("Is current date is after 2020-01-01 :" + localDate.isAfter(LocalDate.ofYearDay(2020, 01)));

    IO.println("Is subtracting time from current date supported by LocalDate class :" + localDate.isSupported(ChronoUnit.MINUTES));
    IO.println("Is subtracting year from current date supported by LocalDate class :" + localDate.isSupported(ChronoUnit.YEARS));

}