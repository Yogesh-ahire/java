public class ShiftOperator {
    public static void main(String args[]) {
      int a = 8;

     // Binary representation of 8 is 1 0 0 0
     // Left shift means append number of 
     // 0’s to the right. 1 0 0 0 0 0 = 32
     System.out.println("a << 2 = " + (a << 2));

     // Binary representation of 8 is 1 0 0 0
     // signed right shift means remove
     // the number of 0’s to the right. 1 0  = 2
     System.out.println("a >> 2 = " + (a >> 2));
       
       int b = 240;
      // Binary representation of 240 is 1 1 1 1 0 0 0 0
      // Unsigned right shift means remove 
      // number of bits to the right and 
      // append into the left 0 0 1 1 1 1 0 0 = 60.
      System.out.println("b >>> 2 = " + (b >>> 2));
     
      }
  }