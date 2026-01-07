package Stream.CheckEmptyString;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CheckEmptyString {
    public static void main(String[] args) {
         List<String> list= Arrays.asList("apple","", "canana", "bherry","", "date");

         List<String> empString= list.stream().filter(String::isEmpty).collect(Collectors.toList());

         System.out.println(empString);


    }
    
    
}
