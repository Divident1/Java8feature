package Comparator.UsingTreeSet;


import java.util.Comparator;

public class Employee implements Comparator<Employee>{
    
    private int id;
    private String name;
    private int marks;
    
    
    public Employee(int id, String name, int marks) {
        this.id = id;
        this.name = name;
      this.marks=marks;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getMarks() {
        return marks;
    }
    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
    }


  /*   @Override
    public int compare(Object o1, Object o2) {
 */
        

    // if(o1.id > o2.id)
    // {
    //     return 1;
    // }
    // else if(o1.id <o2.id)
    // {
    //     return -1;
    // }
    // else {
    //     return 0;
    // }




    @Override
    public int compare(Employee o1, Employee o2) {

        if(o1.id> o2.id)
        {
            return 1;
        }else if(o1.id< o2.id)
        {
            return -1;
        }
        else {
            return 0;
        }
       
    }

}
   

