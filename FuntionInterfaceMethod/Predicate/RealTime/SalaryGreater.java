package FuntionInterfaceMethod.Predicate.RealTime;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

class Employee{
    String name;
    int salary;
    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
    

}

public class SalaryGreater {
    public static void main(String[] args) {

        List<Employee> emp= new ArrayList<Employee>();

        emp.add(new Employee("Gotam",45000));
        emp.add(new Employee("Thakur",75000));
        emp.add(new Employee("Rajat",85000));

        Predicate<Employee> pre= sal -> sal.salary > 50000;


        for(Employee e: emp)
        {
            if(pre.test(e))
            {
                System.out.println(e.salary+" "+e.name);
            }
        }
        
        
    }
}
