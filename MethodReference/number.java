package MethodReference;

import java.util.function.Consumer;


//!For object first create an instance and then check.
class Display{
    public static void show(String message){
System.out.println(message);
    }
}



public class number {

    public static void main(String[] args) {
        Consumer<String> consumer = Display::show;
        consumer.accept("Hello");
    }
    
}
