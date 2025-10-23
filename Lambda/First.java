package Lambda;

@FunctionalInterface
interface MathOperation{
     int operation(int a, int b);
}

public class First {

public static void main(String[] args) {
    
        MathOperation add= (a,b)->a + b;
    MathOperation sub=(a,b)-> a-b;
    System.out.println(add.operation(3,5));
    System.out.println(sub.operation(3,4));
}



    
}

