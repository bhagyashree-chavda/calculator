import java.io.Serializable;

public class Student implements Serializable {
    private  int id ;
    private String name;
    private double grade ;
    private  static  int studentCount = 1;

    public Student(String name , double grade)
    {
        this.name = name ;
        this.grade = grade ;
        this.id = studentCount++;
    }

    public String getName() { return name; }

    public double getGrade() { return grade; }

    public int getId() { return id; }
    @Override
    public String toString()
    {
        return "ID : " +id + "+NAME :" + name + "GRADE :" +grade;
     }

}
