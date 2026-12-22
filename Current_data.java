import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Current_data {
    public static void main(String[] args){
        LocalDate date=LocalDate.now();
        LocalTime time = LocalTime.now();
       

        // Month name
        System.out.println("Month Name: " +
            date.format(DateTimeFormatter.ofPattern("MMMM")));

        // Day name
        System.out.println("Day Name: " +
            date.format(DateTimeFormatter.ofPattern("EEEE")));

        // 12-hour format
        System.out.println("12 Hour Time: " + time.format(DateTimeFormatter.ofPattern("hh:mm:ss a")));

        // 24-hour format
        System.out.println("24 Hour Time: " +
            time.format(DateTimeFormatter.ofPattern("HH:mm:ss")));

    }

    
}
