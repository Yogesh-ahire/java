//sc is shoud be close here to solve all problem

import java.util.*;

public class CheckingforAge {

    public static void main(String args[] ){
        Scanner sc= new Scanner(System.in);
        int age=sc.nextInt();

        if(age>18){
            System.out.println("Adult");
        }
        else{
            System.out.println("Not Adult");
        }
    }
}