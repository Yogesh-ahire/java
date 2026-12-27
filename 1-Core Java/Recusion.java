import java.util.Scanner;

public class Recusion {

    static void fibo(int ffirst, int fsec, int num){
        if (num == 0) 
            return;
        

        System.out.printf("%d\t", ffirst+fsec);

        fibo(fsec, ffirst+fsec, --num);

    }

    static int sum(int num){
        
        if (num == 0) {
            return 0;
        }

        return num + sum(num - 1);
    }

    static int fact(int num) {

        if (num == 0) {
            return 1;
        }

        return num * fact(num - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int number = sc.nextInt();

        int answer1 = fact(number);
        System.out.println("Factorial is: " + answer1);

        int answer2 = sum(number);
        System.out.println("Sum is: " + answer2);

        int ffirst = 0;
        int fsec = 1;
        if( number == 1){
             System.out.printf("%d\t", ffirst);
        }
       else if(number == 2){
         System.out.printf("%d\t", ffirst);
            System.out.printf("%d\t", fsec);
       }
        else{
            System.out.printf("%d\t", ffirst);
            System.out.printf("%d\t", fsec);
            fibo(ffirst,fsec, number-2);
        }
        


        sc.close();
    }
}