import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;

public class hyojunMain {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();
        ZonedDateTime zonedDateTime = ZonedDateTime.now();

        System.out.println("LocalDate :" + date);
        System.out.println("LocalTime :" + time);
        System.out.println("LocalDateTime :" + dateTime);
        System.out.println("ZonedDateTime :" + zonedDateTime);
    }
}