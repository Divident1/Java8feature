package FuntionInterfaceMethod.Functions;

import java.util.function.Function;

public class FunctionApply {
    public static void main(String[] args) {
        
        Function<Integer, Integer> square= n-> n*n;

        System.out.println("Square of 4 :"+ square.apply(4));
    }
}
