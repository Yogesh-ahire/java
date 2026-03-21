import java.util.Random;

class RandomNumGen {
    public static void main(String[] args) {
        Random random = new Random();
        for (int i = 0; i < 7; i++) {
            int a = random.nextInt(9);
            System.out.println(a);
        }
    }
}