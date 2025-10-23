package StringJoiner;

import java.util.StringJoiner;

public class StringJoiner1 {
    public static void main(String[] args) {
        
        StringJoiner hello= new StringJoiner(",","[","]");
        hello.add("Gotam");
        hello.add("Thakur");
        hello.add("Developer");
        hello.add("javaDeveloper");

        System.out.println(hello);
    }
}
