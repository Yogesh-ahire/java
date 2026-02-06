public class Recursion2Fibonacci {
    
    public static void printFIb(int a, int b, int n){
        if(n == 0){
            return;
        }
        int c = a + b;
        System.out.printf("%d\t",c);
        printFIb(b, c, n-1);
    }
    public static void main(String []args){
        int a = 0, b = 1;
        System.out.printf("%d\t",a);
        System.out.printf("%d\t",b);
        int n = 7;
        printFIb(a, b, n-2);
    }
}
 