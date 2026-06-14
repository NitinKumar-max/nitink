 class Student{
    int id;
    String name;
    String course;
    Float fees;
    Student ()
    {
        this.id=2321;
        this.name="Raman";
        this.course="BCA";
        this.fees=150000.0f;
    
    }
    Student( int id, String name, String course, Float fees)
    {
        this.id=id;
        this.name=name;
        this.course=course;
        this.fees=fees;
    }
    void display()
    {
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("Course: "+course);
        System.out.println("Fees: "+fees);
    }
}
public class RevConst{
    public static void main(String[] args) {
        Student obj1 = new Student();
        Student obj2= new Student(2322, "Rohit", "BCA", 150000.0f);
        obj1.display();
        System.out.println("********************");
        obj2.display();
    }

    
}

