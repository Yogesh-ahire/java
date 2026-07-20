import java.util.Scanner;

// Program 5 - check for age
class Program5{
    void check(){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your age: ");
        int age = sc.nextInt();
        
        if(age>=18)
            System.out.println("adult");
        else
            System.out.println("not adult");

        sc.close();
    }
}

// program 4 - constant in java
class Program4{
    void constant(){
      final  float  PI  = 3.14f;
        // PI = 45.4f;
    }
}

// program 3 - input in java
class Program3{
    void in(){
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println(name);
        sc.close(); 
    }
}

// program 2 - print pattern using print function

// program 1 - print hello world
class Program1 {
    void sayHello() {
        System.out.println("hello world");
    }
}

public class Programs1_5 {
    public static void main(String args[]) {
        // Program1 p1 = new Program1();
        // p1.sayHello();

        // Program3 p3 = new Program3();
        // p3.in();

        Program5 p5 = new Program5();
        p5.check();
    }
}