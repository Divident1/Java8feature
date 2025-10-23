package Stream.Reduce;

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

public class Reduce {
    public static void main(String[] args) {
        List<Employee> emp= new ArrayList<Employee>();

        emp.add(new Employee("Gotam",1,3000));
        emp.add(new Employee("Thakur",2,4000));
        emp.add(new Employee("Developer",3,5000));



      int sumsal=emp.stream().map(pro-> pro.salary).reduce(0,(sum,price) -> sum+price);
      System.out.println(sumsal);

        

    }
}
