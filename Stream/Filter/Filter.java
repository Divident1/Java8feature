package Stream.Filter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

public class Filter {
    public static void main(String[] args) {
        List<Employee> emp= new ArrayList<Employee>();

        emp.add(new Employee("Gotam",1,3000));
        emp.add(new Employee("Thakur",2,4000));
        emp.add(new Employee("Developer",3,5000));



        List<Employee> finalStream=emp.stream().filter(e->e.salary>4000).collect(Collectors.toList());

        for(Employee k: finalStream)
        {
            System.out.println(k.empNmae+ " "+k.empId);
        }

    }
}
