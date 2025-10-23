package DateFunctions;

import java.time.LocalTime;

public class LocalTime1 {
    public static void main(String[] args) {
        
        LocalTime time= LocalTime.now();

        System.out.println(time);


        LocalTime afteroneHour= time.plusHours(1);
        System.out.println(afteroneHour);
    }
}
