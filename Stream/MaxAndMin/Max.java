package Stream.MaxAndMin;

import java.util.Arrays;
import java.util.List;

public class Max {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(11, 2, 3, 4, 5, 6,16, 7, 8, 9, 10);

        int max= numbers.stream().min(Integer:: compare).get();

        System.out.println(max);


    }
    
}
