package FuntionInterfaceMethod.Functions;

import java.util.function.Function;

class Employee{
    String name;
    int supervisor_rating;
    public Employee(String name, int supervisor_rating) {
        this.name = name;
        this.supervisor_rating = supervisor_rating;
    }

    
}


public class EmployeeDriver {
    public static void main(String[] args) {
        Function<Employee, String> fc= (emp)-> {
            int rating= emp.supervisor_rating;
            String title="";

            if(rating>8 && rating<10)
            {
               title="wonder fulll man of th match";
            }else if(rating >5 && rating <8)
            {
                title="Not bad" ;
            }else{
                title="Need imporvemnt";
            }
            return title;
        };

        Employee e= new Employee("Andy", 4);
        System.out.println(fc.apply(e));
        
    }
    
}
