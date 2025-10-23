package FuntionInterfaceMethod.PrimitiveVersion;

import java.util.function.IntFunction;

public class IntFunctions {
    public static void main(String[] args) {
        IntFunction <String> intToString= n-> "Number: "+n;

        System.out.println(intToString.apply(5));
    }
}
