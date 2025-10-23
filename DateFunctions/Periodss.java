package DateFunctions;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.Temporal;

public class Periodss {
    public static void main(String[] args) {
        
        Period p=Period.ofDays(6);

        Temporal temp=p.addTo(LocalDate.now());
        System.out.println(temp);
    }
}
