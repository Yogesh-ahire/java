import java.util.*;
public class practiceProblem3 {

    
    public static void avarege(){
        Scanner sc = new Scanner(System.in);
        int Num1 = sc.nextInt();
        int Num2 = sc.nextInt();
        int Num3 = sc.nextInt();
        int avg = (Num1+Num2+Num3)/3;
        System.out.println("Avarege is: "+ avg);

    }

    public static void SumOfFirstOdd() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int odd =0;
        for(int i=1;i<=n;i++){
            if(i%2!=0)
            odd+=i;
        }
        System.out.println("Sum of Odd NUmbers: " + odd );
    }

    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int opp = sc.nextInt();
        switch (opp) {
            case 1:
                avarege();
                break;
            case 2:
                SumOfFirstOdd();
            default:
                break;
        }
        

        
    }

    
}