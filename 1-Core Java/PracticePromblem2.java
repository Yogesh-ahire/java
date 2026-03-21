import java.util.* ;
import java.io.*; 
public class PracticePromblem2 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		float principal = sc.nextInt();
		float rate = sc.nextFloat();
		float time = sc.nextInt();
		float interest =principal*rate*time/100;
		System.out.println((long)interest);
	}
}

