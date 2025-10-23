package ConstructorReference;

import java.util.function.Function;

class Student{
    String name;

    public Student(String name) {
        this.name = name;
    }

    public void display(){
        System.out.println("Name: " + name);
    }
}

public class Parameterizedcon {
    public static void main(String[] args) {
        Function<String, Student> st = Student::new;

        Student s = st.apply("Gotam");

        s.display(); // Output: Name: Gotam
    }
}
