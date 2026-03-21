/*Wrapper Class in java
    the Wrapper class in java provides the mechanism to convert primitive into object and object into primitive.
    Ex. primitive type ----> wrapper class
        boolean              boolean
        int                  Integer
*/

public class JD1WrapperClass {
    public static void main(String[] args) {
        int a  = 25;
        Integer i = Integer.valueOf(a);
        //integer i = a; (autoboxing)
        System.out.println("primitive = " + a);
        System.out.println("Wrapper class = " + i);
        
        int b = i.intValue();
        //int b = i; (unboxing)
        System.out.println("primitive = " + b);
        System.out.println("Wrapper class = " + i);
    }
}
