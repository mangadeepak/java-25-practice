import java.time.LocalDate;
import java.time.Period;

void main() {

    LocalDate now = LocalDate.now();
    LocalDate after45Days = now.plusDays(45);
    IO.println("Now : " + now);
    IO.println("After 45 Days : " + after45Days);

    Period period = now.until(after45Days);
    IO.println("Difference in days of two dates. Eg: 14/Nov/2026 and 15/12/2026 with result (15-14 =1) : " + period.getDays());
    IO.println("Difference in years of two dates. Eg: 14/Nov/2026 and 15/12/2026 with result (15-14 =0) : " + period.getYears());

    Period period1 = Period.ofDays(45);
    IO.println("period1.getDays() :" + period1.getDays());
    IO.println("period1.toTotalMonths() :" + period1.toTotalMonths());

    Period period2 = Period.ofYears(10);
    IO.println("period2.getYears() :" + period2.getYears());
    IO.println("period2.getDays() :" + period2.getDays());
    IO.println("period2.toTotalMonths() :" + period2.toTotalMonths());

    Period period3 = Period.between(now, after45Days);
    IO.println("period3.getDays() :" + period3.getDays());
    IO.println("period3.getMonths() :" + period3.getMonths());
    IO.println("period3.getYears() :" + period3.getYears());

}