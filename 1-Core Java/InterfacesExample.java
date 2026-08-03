
interface Computer {
    void code();
}

class Laptop implements Computer {

    @Override
    public void code() {
        System.out.println("code, compile, run!");        
    }
    
}

class DeckStop implements Computer {
    public void code(){
        System.out.println("code, compile, run! : faster...");
    }
}

class Developer {
    public void devApp(Computer machine){
        machine.code();
    }
}

public class InterfacesExample {
    public static void main(String args[]){
        Computer lap = new Laptop();
        Computer desk = new DeckStop();

        Developer dev = new Developer();

        dev.devApp(desk);
        dev.devApp(lap);

    }
}