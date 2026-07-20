// package Sample;
//javac -d . Sample.java (for complilation)
public class sample {
    public static void display(int x) {
        System.out.println(x);
    }

    // public static int display(int y){ error the return type does not play role in overloading
    //     System.out.println(y);
    //     return 0;
    // }
    public static void main(String[] args) {

        // boolean 
        char a = 'A';
        int b = (int)a;
        System.out.println(b); 
    }
}
