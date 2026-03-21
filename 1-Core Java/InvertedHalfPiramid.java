public class InvertedHalfPiramid {

    public static void main(String args[]){
      int n=4;
      //outer for loop for lines
      for(int i=1;i<=n;i++){
        //internal loop --> print space
        for(int j=1; j<=n-i;j++){
            System.out.print(" ");
        }
        for(int j=1; j<=i;j++){
            System.out.print("*");
        }
        System.out.println();
      }
    }
}
