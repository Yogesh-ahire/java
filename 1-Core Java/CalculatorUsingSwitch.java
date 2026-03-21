import java.util.*;

public class CalculatorUsingSwitch {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int a=sc.nextInt();
        System.out.print("Enter Second Number: ");
        int b=sc.nextInt();
        System.out.println("Enter 1-Addition");
        System.out.println("Enter 2-Substraction");
        System.out.println("Enter 3-Multiplication");
        System.out.println("Enter 4-Division");
        System.out.print("Enter 5-TO Get Reminder: ");
        int operator=sc.nextInt();
        switch (operator) {
            case 1:System.out.println(a+b);
            break;
            case 2:System.out.println(a-b);
            break;
            case 3:System.out.println(a*b);
            break;
            case 4:System.out.println(a/b);
            break;
            case 5:System.out.println(a%b);
            break;
            default:System.out.println("Invalid Number");
            
        }
    }
}
