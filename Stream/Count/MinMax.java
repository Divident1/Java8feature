package Stream.Count;

import java.util.ArrayList;
import java.util.List;


class Employee{
    String empNmae;
    int empId;
    int salary;
    public Employee(String empNmae, int empId, int salary) {
        this.empNmae = empNmae;
        this.empId = empId;
        this.salary = salary;
    }


    
}

public class MinMax {
    public static void main(String[] args) {
        List<Employee> emp= new ArrayList<Employee>();

        emp.add(new Employee("Gotam",1,3000));
        emp.add(new Employee("Thakur",2,4000));
        emp.add(new Employee("Developer",3,5000));



      long count=emp.stream().filter(e->e.salary>2000).count();
      System.out.println(count);


    }
}
