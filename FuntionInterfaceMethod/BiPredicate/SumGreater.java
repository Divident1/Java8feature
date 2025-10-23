package FuntionInterfaceMethod.BiPredicate;

import java.util.function.BiPredicate;
//! It give's output in boolean and it takes two input.
public class SumGreater {
    public static void main(String[] args) {
        

        BiPredicate<Integer, Integer> sumgreater= (a,b)-> (a+b)>10;

        System.out.println(sumgreater.test(2,5));
        System.out.println(sumgreater.test(9,4));
    }
}
