package Stream.WordtoUpperCase;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WordtoUpper {
    
    public static void main(String[] args) {
        
        List<String> words = Arrays.asList("hello", "world", "java", "stream");

        List<String> upWord= words.stream().map(String::toUpperCase).collect(Collectors.toList());

        System.out.println(upWord);

    }
}
