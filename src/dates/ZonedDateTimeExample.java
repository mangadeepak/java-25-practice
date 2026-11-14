import java.time.ZoneId;
import java.time.ZonedDateTime;

void main() {
    ZonedDateTime now = ZonedDateTime.now();
    IO.println("now() : " + now);
    IO.println("offst() : " + now.getOffset());
    IO.println("zone() : " + now.getZone());
    //ZoneId.getAvailableZoneIds().forEach((zone)->System.out.println(zone));
    IO.println("Chicago Zone Time: "+ZonedDateTime.now(ZoneId.of("Asia/Calcutta")));
}