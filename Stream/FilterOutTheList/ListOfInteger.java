package Stream.FilterOutTheList;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ListOfInteger {
    public static void main(String[] args) {
        
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25);

        List<Integer> list= numbers.stream().filter(n -> n%2==0).collect(Collectors.toList());

        System.out.println(list);
    }
}
