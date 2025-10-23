package FuntionInterfaceMethod.Functions;

import java.util.function.Function;

public class FunctionChaining {
    public static void main(String[] args) {
        
        Function<Integer, Integer> f1= n-> n*10;
         Function<Integer, Integer> f2= n-> n*100;

         System.out.println("Number is:"+ f1.andThen(f2).apply(6));

    }
}
