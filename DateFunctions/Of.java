package DateFunctions;

import java.time.Period;

public class Of {
    public static void main(String[] args) {
        
        Period p = Period.of(2025, 10 , 2);

        System.out.println(p.toString());
    }
}
