package DateFunctions;

import java.time.LocalDate;

public class LocalDate1 {
    public static void main(String[] args) {
        
        LocalDate date = LocalDate.now();
        
        System.out.println(date);

        LocalDate tomorrow= date.plusDays(1);
        System.out.println(tomorrow);

        LocalDate yesterday= date.minusDays(1);
        System.out.println(yesterday);
        System.out.println(date.isLeapYear());


        LocalDate leap= LocalDate.of(2017, 5, 12);
        System.out.println(leap.isLeapYear());
    }
}
