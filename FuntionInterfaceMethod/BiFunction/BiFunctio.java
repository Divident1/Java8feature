package FuntionInterfaceMethod.BiFunction;

import java.util.function.BiFunction;


//! Takes three input and produce 1 output
public class BiFunctio {
    public static void main(String[] args) {
        
        BiFunction<Integer, Integer, Integer> sum = (a,b)-> a+b;

        System.out.println(sum.apply(3,5));
        
    }
}
