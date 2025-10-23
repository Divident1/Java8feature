package DateFunctions;

import java.time.OffsetTime;

public class Offset {
    public static void main(String[] args) {
        OffsetTime oft= OffsetTime.now();
        System.out.println(oft);


        int hr= oft.getHour();
        System.out.println(hr);

        int min =oft.getMinute();
        System.out.println(min);

        int ss= oft.getSecond();
        System.out.println(ss);
    }
}
