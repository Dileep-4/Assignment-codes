import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Dates{

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        try {

            String stdt = in.nextLine();
            String enddt = in.nextLine();

            LocalDate startDate = LocalDate.parse(stdt ,formatter);
            LocalDate endDate = LocalDate.parse(enddt, formatter);
            
            long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);
            System.out.println("Number of days between the two dates: " + Math.abs(daysBetween));
        } catch (Exception e) {
            System.out.println("Invalid date format!");
        }
    }
}
