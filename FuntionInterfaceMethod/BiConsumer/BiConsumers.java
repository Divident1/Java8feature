package FuntionInterfaceMethod.BiConsumer;

import java.util.function.BiConsumer;

public class BiConsumers {
    public static void main(String[] args) {
        BiConsumer<String, String> con= (s1,s2)->  System.out.println(s1+ " "+s2);

        con.accept("Gotam", "Singh");
    }
}
