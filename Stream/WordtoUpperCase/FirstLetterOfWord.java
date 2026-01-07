package Stream.WordtoUpperCase;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FirstLetterOfWord {
      public static void main(String[] args) {
        
        List<String> words = Arrays.asList("hello", "world", "java", "stream");

        List<String> upWord= words.stream().map(word-> word.substring(0,1).toUpperCase()+word.substring(1)).collect(Collectors.toList());

        System.out.println(upWord);

    }
}
