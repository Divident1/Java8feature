package FuntionInterfaceMethod.Functions;

import java.util.function.Function;

public class Compose {
    //! In compose f2 will execute first and then f1 but in andthen it is reversed.
     public static void main(String[] args) {
        
        Function<Integer, Integer> f1= n-> n*10;
         Function<Integer, Integer> f2= n-> n+5;

         System.out.println("Number is:"+ f1.compose(f2).apply(6));

    }
}
