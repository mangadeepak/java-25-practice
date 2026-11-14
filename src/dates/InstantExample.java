import java.time.Duration;
import java.time.Instant;

void main() {

    Instant now = Instant.now();
    IO.println(now);

    IO.println("getNano() : " + now.getNano());
    IO.println("getEpochSecond() : " + now.getEpochSecond());

    IO.println("ofEpochMilli() : "+ Instant.ofEpochSecond(0));

    Instant instant1 = Instant.now();
    
    IO.println("Diff in nano : "+ Duration.between(now, instant1).getNano());
}