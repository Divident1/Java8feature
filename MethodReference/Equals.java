package MethodReference;

import java.util.function.BiPredicate;

public class Equals {
    public static void main(String[] args) {
        BiPredicate<String, String> ok= String::equals;

        System.out.println(ok.test("Gotam","Gotam"));
    }
}
