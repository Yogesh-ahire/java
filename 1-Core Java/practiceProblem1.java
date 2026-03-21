import java.util.Scanner;

class practiceProblem1 {
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String name = sc.next();
		int age = sc.nextInt();
		System.out.printf("The name of the person is %s and the age is %d",name,age);
	}
}