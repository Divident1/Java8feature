package Optional;

import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Optional_Basic_Example {
    public static void main(String[] args) {

        // ----------- isEmpty -----------
        Optional<String> opt1 = Optional.of("Hello");
        System.out.println(opt1.isEmpty()); // false

        // ----------- isPresent -----------
        Optional<String> opt2 = Optional.empty();
        System.out.println(opt2.isPresent()); // false


        Predicate<String> pre1 = (n) -> n.equals("Andy");
        Optional<String> opt3 = Optional.of("Andy");
        opt3.ifPresent(name -> System.out.println(pre1.test(name))); // true

    
        Predicate<String> pre2 = (n) -> n.equals("Ronny");
        String abc[] = new String[4];
        String name = Optional.ofNullable(abc[1]).orElse("John");
        System.out.println(name); // John

       
        Supplier<String> supplier = () -> "Default Name";
        String defName = Optional.ofNullable(abc[1]).orElseGet(() -> supplier.get());
        System.out.println(defName); // Default Name
    }
}

