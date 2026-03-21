    /*    Solid Rectangle -->
            *****
            *****
            *****
            *****
    */        

import java.util.*;

public class SolidRectangle {

    public static void main(String arg[]){
        Scanner sc= new Scanner(System.in);
       System.out.println("Enter the Rows");
       int a=sc.nextInt();
       System.out.println("Enter the Columns");
       int b=sc.nextInt();
        
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}