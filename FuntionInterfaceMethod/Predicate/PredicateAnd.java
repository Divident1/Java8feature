package FuntionInterfaceMethod.Predicate;

import java.util.function.Predicate;

public class PredicateAnd {
    public static void main(String[] args) {
        
        Predicate<Integer> i1 = (i)-> i>100;
        Predicate<Integer> i2 = (i3)-> i3<500;

        Predicate<Integer> i1andi2 = i1.and(i2);

        boolean test1= i1andi2.test(300);

        System.out.println(test1);
        
    }
}
