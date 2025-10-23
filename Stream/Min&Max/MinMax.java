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



       Employee maxEmp = emp.stream()
                     .max((e1, e2) -> Integer.compare(e1.salary, e2.salary))
                     .get();

Employee minEmp = emp.stream()
                     .min((e1, e2) -> Integer.compare(e1.salary, e2.salary))
                     .get();


    }
}
