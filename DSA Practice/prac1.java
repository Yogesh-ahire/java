
import java.util.Scanner;
public class prac1 {

 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 // Input dimensions of the matrices
 System.out.print("Enter the number of rows: ");
 int rows = scanner.nextInt();
 System.out.print("Enter the number of columns: ");
 int columns = scanner.nextInt();
 // Declare and initialize matrices
 int[][] matrix1 = new int[rows][columns];
 int[][] matrix2 = new int[rows][columns];
 int[][] resultMatrix = new int[rows][columns];
 // Input elements for the first matrix
 System.out.println("Enter elements of the first matrix:");
 for (int i = 0; i < rows; i++) {
 for (int j = 0; j < columns; j++) {
 System.out.print("Enter element at position (" + i + "," + j + "): ");
 matrix1[i][j] = scanner.nextInt();
 }
 }
 // Input elements for the second matrix
 System.out.println("Enter elements of the second matrix:");
 for (int i = 0; i < rows; i++) {
 for (int j = 0; j < columns; j++) {
 System.out.print("Enter element at position (" + i + "," + j + "): ");
 matrix2[i][j] = scanner.nextInt();
 }
 }
 // Perform addition of the two matrices
 for (int i = 0; i < rows; i++) {
 for (int j = 0; j < columns; j++) {
 resultMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
 }
 }
 // Display the result matrix
 System.out.println("Resultant Matrix after Addition:");
 for (int i = 0; i < rows; i++) {
 for (int j = 0; j < columns; j++) {
 System.out.print(resultMatrix[i][j] + " ");
 }
 System.out.println();
 }

 scanner.close();
 }
}
