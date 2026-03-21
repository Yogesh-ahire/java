import java.util.*;
import java.lang.*;
import java.io.*;

public class DSAProblem3 {


	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-->0){
		    int x = sc.nextInt();
		    String resultOFMatch = sc.next();
		    int carlsenPoint = 0;
		    for(int i = 0;i<resultOFMatch.length();i++){
		        if(resultOFMatch.charAt(i)=='C'){
                    int resultPrice = 60*x;
		            carlsenPoint = carlsenPoint + resultPrice;
		        }
		        if(resultOFMatch.charAt(i)=='D'){
                    int resultPrice = 55*x;
		            carlsenPoint = carlsenPoint + resultPrice;
		        }
		        
		    }
		    System.out.println(carlsenPoint);
		    
		}

	}
}
