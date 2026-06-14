 import java.util.Scanner;
 public class ArrayP1 {
    public static void main(String[]args) {
        int java[]=new int[10];
        int dbms[]=new int[10];
        int statis[]=new int [10];
        int sum[]=new int[10];
        Scanner sc= new Scanner(System.in);
        for(int i=0;i<java.length;i++){ 
            System.out.println("enter java marks:"+(i+1));
            java[i]=sc.nextInt();
        }
        for(int j=0;j<dbms.length;j++){
            System.out.println("enter dbms marks:"+(j+1));
            dbms[j]=sc.nextInt();
        }
        for(int k=0;k<statis.length;k++){
            System.out.println("enter statis marks:"+(k+1));
            statis[k]=sc.nextInt();  
        }
        for(int i=0;i<java.length;i++){
            sum[i]=java[i]+dbms[i]+statis[i];
        }
        System.out.println("student   java  dmbs  statis  total");
        for(int i=0;i<java.length;i++){
            System.out.println((i+1)+"     "+java[i]+"     "+dbms[i]+"    "+statis[i]+"   "+sum[i]);
        }
    }

    }

    

