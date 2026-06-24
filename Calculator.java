import java.util.*;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter the numbers a and b");
          System.out.print("a = ");
        int a = sc.nextInt();
       
         System.out.print("b = ");
        int b = sc.nextInt();
       
        int calci;
        System.out.println("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division ");

        System.out.println("Enter your choice");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                calci = a + b;
                System.out.println(calci);
                break;

                case 2:
                calci = a - b;
                System.out.println(calci);
                break;

                case 3:
                calci = a * b;
                System.out.println(calci);
                break;

                case 4:
                calci = a / b;
                System.out.println(calci);
                break;

                case 5:
                System.out.println("Invalid input");
                break;
               
        }
        
       
    }
}
