import java.util.Scanner;
public class DSAProblem1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();

            // Your code goes here
                String DNASeq = "";
           
                for(int j=0;j<n;j++){
                    if(j%2!=0){
                        continue;
                    }
                    String newString="";
                    char firstEle = s.charAt(j);
                    char secondEle = s.charAt(j+1);
                    newString=newString+firstEle+secondEle;
                    switch(newString){
                        case "00": DNASeq += 'A';
                        break;
                        case "01": DNASeq += 'T';
                        break;
                        case "10": DNASeq += 'C';
                        break;
                        case "11": DNASeq += 'G';
                    }
                }
           
                System.out.println(DNASeq);
        }
    }
}

