import java.util.Scanner;

// Program 12 - 180 degree inverted half piramid
/*
    *
   **
  ***
 ****  
*/
class Program12{
    void piramid(int n){
        for(int i = 1; i <= n; ++i){
            if(i==50)
                System.out.println("this is 50th line");
            // to print spaces
            for(int j = 1; j <= n-i; ++j){
                System.out.print(" ");
            }
            // to print *
            for(int j = 1; j<=i; ++j){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


// Program 11 - print Solid / hollow rectangle
/* 1st          2nd

******       ******
******       *    *
******       *    *
******       ******

*/
class Program11{
    void solidReq(int n, int m){
        for(int i = 0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    void hollowReq(int n, int m){
        //outer loop for rows
        for(int i = 0; i<n; ++i){
            //inner loop for colums 
            for(int j = 0; j<m; ++j){
                if(i==0 || j==0 || i == n-1 || j == m-1)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}



// Program 10  -  example of class level variable 

// Program 9 - print first n natural numbers 
class Program9{
    void printn(int n){
        for(int i  = 1; i<=n; i++){
            System.out.print(i + " ");
        }
    }
}

// program 8 print number 0 to 10


// program 7 - print greeting switch
class Program7{
    void greet(){
        Scanner sc = new Scanner(System.in);
        System.out.print("1: Hello  2: Namaste ");
        int button = sc.nextInt();
        switch(button){
            case 1: System.out.println("Hello");
                break;
            case 2: System.out.println("Namaste");
                break;
            default: System.out.println("invalid input");
        }
        sc.close();
    }
}

// program 6 - comparing 2 numbers if else


public class Programs6_12 {
    public static void main(String[] args) {

        Program12 p12 = new Program12();
        p12.piramid(100);

        // Program11 p11 = new Program11();
        // p11.solidReq(4, 5);
        // System.out.println();
        // p11.hollowReq(4, 5);

        // Program9 p9 =  new Program9();
        // p9.printn(45);

        /*cammand line arguments 
        System.out.println(args.length);
        for(String s : args){
            System.out.println(s);
        }*/

        // Program6 p7 = new Program6();
        // p6.greet();
        
    }
}
