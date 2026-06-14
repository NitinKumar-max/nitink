import java.util.Scanner;
public class CalculatorMenu {
    public static void main(String[]agrs){
        float num1,num2;
        char operator;
        Scanner sc = new Scanner(System.in);
        System.out.println(" Welcome to menu Drive Calculator");
        System.out.println("+: addition of two number");
        System.out.println(" - : subtraction of two number");
        System.out.println(" * : multipication of two number");
        System.out.println("/ : division of two number");
        System.out.println("Enter your option(+,-,*,/):");
        operator=sc.next().charAt(0);
        System.out.println("Enter first number");
        num1=sc.nextFloat();
        System.out.println("Enter second numder");
        num2=sc.nextFloat();
        switch (operator){
        case '+': System.out.println("add:"+ num1+num2);
        break;
         case '-': System.out.println("sub:"+ (num1-num2));
        break;
         case '*': System.out.println("multi:"+ num1*num2);
        break;
         case '/': System.out.println("divide:"+ num1/num2);
        break;
        default: System.out.println("your choice");
        break;

        }
    } 
}
