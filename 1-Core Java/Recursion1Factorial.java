import java.util.*; 
public class Recursion1Factorial {

    static int calFactorial(int n){

        if (n==0)
        return 1;

        return n*calFactorial(n-1);
    }
    public static void main(String []args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int factorial = calFactorial(n);
        System.out.println(factorial);
    }
}
