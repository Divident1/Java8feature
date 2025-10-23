package DefaultMethod;

interface A{
    default void hello(){
        System.out.println("keese ho");
    }
}

class B{
    public void hello(){
        System.out.println("Thik ho");
    }
}



 class RuleFirst extends B implements A {
    
}
public class DriverClass{
    public static void main(String[] args) {
    B h= new B();
    h.hello();
    }
}


