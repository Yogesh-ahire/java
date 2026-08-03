class Hi implements Runnable{
    public void run(){
        for(int i = 0; i<5; i++){
            System.out.println("Hi");
        }
    }
}

class Hello implements Runnable{
   public void run(){
        for(int i = 0; i<5; i++){
            System.out.println("Hello");
        }
    }
}

public class ExampleThread{
    public static void main(String[] args) {
        Runnable h1 = new Hi();
        Runnable h2 = new Hello();
       
        Thread t1 = new Thread(h1);
        Thread t2 = new Thread(h2);

        t1.start();
        t2.start();
    }
}