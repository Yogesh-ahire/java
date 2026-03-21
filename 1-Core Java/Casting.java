public class Casting {

    public static void main(String[] args) {
        int a  = 9;
        System.out.println(a);
        char c = (char)a ;
        System.out.println(c);
        System.out.println(a);
        a = c;
        System.out.println(a);
        char a1 = c;
        System.out.println(a1);
    }
}