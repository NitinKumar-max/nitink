abstract class A{
    int x;
    abstract void putData();
    void getData()
    {
        x=200;
    }
}
class B extends A{
    void putData()
    {
        super.x=100;
    }
    void display(){
        getData();
        System.err.println("class B");
        System.err.println("value of x"+x);
    }
}





public class FinalClass {
    public static void main (String[] args ) {

    }
    
}
