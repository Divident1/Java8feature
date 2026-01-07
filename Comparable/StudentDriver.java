package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;

public class StudentDriver {
    public static void main(String[] args) {
        


        TreeSet<Student> studentDb= new TreeSet<Student>();


        studentDb.add(new Student(104,"Gotam",50));
        studentDb.add(new Student(103,"Rajat",67));
        studentDb.add(new Student(102,"aman",38));
        studentDb.add(new Student(108,"Raju",20));
        studentDb.add(new Student(108,"Gotam",20));

        System.out.println("Sorted Students:");
        for (Student s : studentDb) {
            System.out.println(s);
        }
    }
}
