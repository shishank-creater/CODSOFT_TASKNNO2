import java.util.Scanner;

public class pro1{



     public static void main(String[] args){
         int marks1;
         int marks2;    
         int marks3;
         Scanner obj = new Scanner(System.in);
         System.out.println("enter the marks of subject 1;");
         marks1= obj.nextInt();
         System.out.println(" enter the marks of subject 2:");
         marks2= obj.nextInt();
         System.out.println("enter the marks of subject 3:");
         marks3= obj.nextInt();
         int total= marks1+marks2+marks3;
         float percentage= (float)total/3;

         System.out.println("your percentage is "+ percentage+ "%");
obj.close();



     }
}
