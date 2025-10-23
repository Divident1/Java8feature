package FuntionInterfaceMethod.Predicate;

import java.util.function.Predicate;

public class PredicateNegate {
    public static void main(String[] args) {
        Predicate<Integer> p1 = (i)-> i>100;
        Predicate<Integer> pnegate=p1.negate();

        boolean istrue=  pnegate.test(30);
        System.out.println("30 is less than 100:"+istrue);
        
    }
}
