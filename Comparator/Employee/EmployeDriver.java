package Comparator.Employee;

import java.util.ArrayList;
import java.util.Collections;

public class EmployeDriver {
    public static void main(String[] args) {
        
        Employee sortedById;

        ArrayList<Employee> EmployeeDb= new ArrayList<Employee>();


        EmployeeDb.add(new Employee(104,"Gotam",50));
        EmployeeDb.add(new Employee(103,"Rajat",67));
        EmployeeDb.add(new Employee(102,"aman",38));
        EmployeeDb.add(new Employee(108,"Raju",20));

        System.out.println("_________________Before sortngn");

        for (Employee employee : EmployeeDb) {
            System.out.println(employee);
        }


        System.out.println("_--------------------");

        /* Collections.sort(EmployeeDb, new SortById() ); */
         Collections.sort(EmployeeDb, (a,b)-> Integer.compare(a.getId(), b.getId())  );
       for (Employee employee : EmployeeDb) {
        

         System.out.println(employee);
       }

    }
}
