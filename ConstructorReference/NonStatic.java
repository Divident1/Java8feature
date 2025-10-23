package ConstructorReference;

import java.util.function.Supplier;

class Student{
    Student(){
        System.out.println("Kese ho jnab");
    }
}

public class NonStatic {
    public static void main(String[] args) {
        Supplier<Student> st=Student::new;
        Student sts= new Student();
        
        
    }
}
