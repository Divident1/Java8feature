package FuntionInterfaceMethod.Functions;

import java.util.function.Function;

public class FunctionLength {
    public static void main(String[] args) {
        
        Function<String, Integer> strlength= n -> n.length();

        System.out.println("Lengh of this is:"+strlength.apply("Gotam"));
    }
}
