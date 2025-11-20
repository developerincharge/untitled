package coding;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Formatter;
import java.util.GregorianCalendar;

public class DateAndTime {
    public static void main(String[] args) {

        int day, month, year;
        int seconds, minute, hour;

        GregorianCalendar gc = new GregorianCalendar();

        day = gc.get(GregorianCalendar.DAY_OF_MONTH);
        month = gc.get(GregorianCalendar.MONTH);
        year = gc.get(GregorianCalendar.YEAR);

        seconds = gc.get(GregorianCalendar.SECOND);
        minute = gc.get(GregorianCalendar.MINUTE);
        hour = gc.get(GregorianCalendar.HOUR);


        System.out.println("Today Date is " + day + "/" + (month+1)+ "/" + year);
        System.out.println("Time is " + hour + ":" + minute + ":" + seconds);

        System.out.println("##########################################");

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current Date and Time: " + dtf.format(now));

    }
}
