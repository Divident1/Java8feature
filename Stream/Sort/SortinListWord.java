package Stream.Sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class SortinListWord {
    public static void main(String[] args) {


        List<String> list= Arrays.asList("apple", "canana", "bherry", "date");
        List<String> sortlist= list.stream().sorted().collect(Collectors.toList());

        System.out.println(sortlist);
        
    }
}
