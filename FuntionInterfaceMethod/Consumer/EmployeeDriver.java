package FuntionInterfaceMethod.Consumer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

class Employee{
    String name;
    int empId;
    public Employee(String name, int empId) {
        this.name = name;
        this.empId = empId;
    }

    
}



public class EmployeeDriver {
    public static void main(String[] args) {
        
        List<Employee> li = new ArrayList<Employee>();
        
        li.add(new Employee("Gotam",1));
        li.add(new Employee("Thakur",2));

        Consumer<Employee> co= emp-> {
            System.out.println(emp.name+" "+ emp.empId);
        };
        for(Employee e: li)
        {
            co.accept(e);
        }

    }
}
