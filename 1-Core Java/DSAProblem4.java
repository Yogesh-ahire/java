import java.util.*;
import java.lang.*;
import java.io.*;
public class DSAProblem4 {
    
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc =new Scanner(System.in);

		int t = sc.nextInt();
		while(t-->0){
		    String n = sc.next();
		   String result = "";
		    for(int i = n.length()-1;i>=0;i--){
		        if(n.charAt(i) == '9'){
		            result = '0' + result;
		        }
		        if(n.charAt(i)<9){
		            char incrementchar = (char)(n.charAt(i)+1);
		            result = n.substring(0, i)+ incrementchar + result;
                    break;
		        }
		    }
		    
		    if(result.charAt(0)=='0'){
		        result = '1' + result;
		    }
		    
		    System.out.println(result);
		}

	}
}
