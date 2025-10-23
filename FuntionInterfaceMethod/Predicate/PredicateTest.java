package FuntionInterfaceMethod.Predicate;

import java.util.function.Predicate;

public class PredicateTest {
    
     public static void main(String[] args) {
        
        Predicate<Integer> i1 = (i)-> i>100;

        boolean test1= i1.test(300);

        System.out.println(test1);
        
    }
}
