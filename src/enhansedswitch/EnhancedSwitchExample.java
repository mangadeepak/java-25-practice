import java.time.Month;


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

void main() {

    IO.println("Number of days : " +getDaysV2(Month.AUGUST, 2026));
    IO.println("Number of days : " +getDaysV3(Month.AUGUST, 2026));
    IO.println("Number of days : " +getDaysV4(Month.FEBRUARY, 2026));

}
