import java.util.Scanner;
class IFElse1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        if(input % 5 == 0 && input % 3 == 0){
            System.out.print("Apurva");
        }
        else if(input % 5 == 0){
            System.out.println("Riya");
        }
        else if(input % 3 == 0){
            System.out.println("Banu");
        }
        else{
            System.out.println("Isha");
        }

        sc.close();
    }
}