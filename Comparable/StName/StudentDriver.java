package Comparable.StName;


import java.util.ArrayList;
import java.util.Collections;

public class StudentDriver {
    public static void main(String[] args) {
        

        

        ArrayList<Student> studentDb= new ArrayList<Student>();


        studentDb.add(new Student(104,"Gotam",50));
        studentDb.add(new Student(103,"Rajat",67));
        studentDb.add(new Student(102,"aman",38));
        studentDb.add(new Student(108,"Raju",20));


        Collections.sort(studentDb);

        System.out.println("Sorted Students:");
        for (Student s : studentDb) {
            System.out.println(s);
        }
    }
}
