import java.util.Scanner;
public class Area {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        float area,l,b,r,side;
        float PI=3.14f;
        int options;
        char ch='y';
        do { 
            System.out.println(" area ");
            System.out.println(" circle");
             System.out.println(" rectangle ");
             System.out.println(" square ");
             options=sc.nextInt();
             switch(options)
             {
                case 1:
                    System.out.println("enter radius of circle");  
                    r=sc.nextFloat();
                    area=PI*r*r;
                    System.out.println("area of circle is =");
                break;
                case 2 :
                    System.out.println("enter the length of rectangle");   
                    l=sc.nextFloat();
                    System.out.println("enter the breath of rectangle");
                    b=sc.nextFloat();
                    area=l*b;
                break;
                case 3:
                     System.out.println("enter the side of square");     
                     side=sc.nextFloat();
                     area=side*side;
                      System.out.println("area of square is ");  
                break;
                default:
                     System.out.println("invalid input");  
             }
              System.out.println("do you wish to continue(y/n)");  
              ch=sc.next().charAt(0);     
        } while (ch=='y');
        
    }

}

    

