package FuntionInterfaceMethod.Predicate.RealTime;

import java.util.function.Predicate;

class EmployeeValidation {
    // Fields are now private
    private int empId;
    private String empName;
    private double salary;

    public EmployeeValidation(int empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }
    
    // Public "getter" methods to access private data
    public String getEmpName() {
        return empName;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public int getEmpId() {
        return empId;
    }
}

public class PredicateValidation {
    public static void main(String[] args) {
        
        EmployeeValidation e1 = new EmployeeValidation(1, "Gotam", 2323.32);
        EmployeeValidation e2 = new EmployeeValidation(2, "Thakur", 2332.32);

        // Use the getter method in the lambda
        Predicate<EmployeeValidation> emp = (emp1) -> emp1.getSalary() > 2330.0;
        
        boolean isTrue = emp.test(e2);
        
        // Use the getter method for the name, too
        System.out.println(e2.getEmpName() + " salary is greater than 2330: " + isTrue);
    }
}