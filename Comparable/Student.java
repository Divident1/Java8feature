package Comparable;

public class Student implements Comparable<Student> {
    private int id;
    private String name;
    private double marks;
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getMarks() {
        return marks;
    }
    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
    }
    @Override
    public int compareTo(Student student) {
        if (this.id > student.id) {
            return 1;
        } else if (this.id < student.id) {
            return -1;
        } else {
              return this.name.compareTo(student.name);
            /*   return 0; */
        }
    }


    

    
    }


    

