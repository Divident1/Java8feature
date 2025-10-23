package FuntionInterfaceMethod.Predicate.RealTime;

import java.util.function.Predicate;

public class ValidationLength {
    public static void main(String[] args) {
        String emp[]={"Ram", "Gotam", "Shyam", "Ravi", "Heera"};

        Predicate<String> str= i-> i.length()>4;

        for(String e: emp)
        {
           if(str.test(e))
           {
   
            System.out.println(e);
           }
        }
    }
}
