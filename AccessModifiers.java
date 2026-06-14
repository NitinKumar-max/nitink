class MyClass {
    private String name;
    int age;
    protected float salary;

    private void getEmpName(){
        name="Nitin Gola";
    }
        void getEmpAge(){
            getEmpName();
            age=25;
        }
        protected void getEmpSalary(){
            salary=50000.0f;
        }
    public void display(){  
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Salary:"+salary);
    }
}

public class AccessModifiers {
    public static void main(String[]args){
        MyClass obj = new MyClass();
    
        obj.getEmpAge();
        obj.getEmpSalary();
        obj.display();
        //  = "Nitin Gola";
        // obj.age = 25;
        // obj.salary = 50000.0f;
    }


}
