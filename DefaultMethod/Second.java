package DefaultMethod;

interface A {
    default void G() {
        System.out.println("I am A");
    }
}

interface B {
    default void G() {
        System.out.println("i am second");
    }
}

class C implements A, B {
    @Override
    public void G() {
        B.super.G();   
    }
}

public class Second {
    public static void main(String[] args) {
        C c = new C();
        c.G();
    }
}
