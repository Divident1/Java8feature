package DateFunctions;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;

public class LocalDateTime1 {
    public static void main(String[] args) {
        

        LocalDateTime datetime= LocalDateTime.now();
        System.out.println(datetime);

        DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd-MM-yyyy HH::mm:ss");
        String afterFomratter= datetime.format(formatter);
        System.out.println(afterFomratter);


        System.out.println("Day of the date:"+datetime.get(ChronoField.DAY_OF_MONTH));
System.out.println("Day of the date:"+datetime.get(ChronoField.DAY_OF_WEEK));
System.out.println(datetime.getDayOfWeek());


    }
}
