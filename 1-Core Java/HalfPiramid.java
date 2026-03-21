/*  Half Piramid -->
          *
          **
          ***
          ****
*/

public class HalfPiramid {

    public static void main(String args[]){
        int n=4;
    /*  use for(int i=n; i<=1; i--) condition for reflected pattern -->
            ****
            ***
            **
            *
    */
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}