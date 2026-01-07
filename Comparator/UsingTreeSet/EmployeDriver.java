package Comparator.UsingTreeSet;


import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;

public class EmployeDriver {
    public static void main(String[] args) {
        
        Employee sortedById;

        TreeSet<Employee> EmployeeDb= new TreeSet<Employee>(new SortBySalary());


        EmployeeDb.add(new Employee(104,"Gotam",50));
        EmployeeDb.add(new Employee(103,"Rajat",67));
        EmployeeDb.add(new Employee(102,"aman",38));
        EmployeeDb.add(new Employee(108,"Raju",20));

        System.out.println("_________________Before sortngn");

        for (Employee employee : EmployeeDb) {
            System.out.println(employee);
        }


        System.out.println("_--------------------");
       for (Employee employee : EmployeeDb) {
        

         System.out.println(employee);
       }

    }
}
