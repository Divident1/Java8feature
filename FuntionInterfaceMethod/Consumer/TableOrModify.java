package FuntionInterfaceMethod.Consumer;

import java.util.function.Consumer;

public class TableOrModify {
    public static void main(String[] args) {
        
        Consumer<Integer> co= table-> {
            for(int i=1;i<=10;i++)
            {
               System.out.println(i * table);;
            }
        };

        co.accept(3);
    }
}
