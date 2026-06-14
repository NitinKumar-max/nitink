class MyClass {
      String name;
     void getData(){
        name="jhon";

    }
    public void display(){
        getData();
        System.out.println("Name:"+name);
    }
}
public class DefaultClass {
    public static void main(String[]args){
            MyClass obj = new MyClass();
            obj.display();
            obj.getData(); 
            obj.name = "doe";
            System.out.println("Name:"+obj.name);
    }
}


