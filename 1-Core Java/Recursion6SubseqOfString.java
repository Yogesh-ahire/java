// import java.util.HashSet;
//comments for unique subsequences code logic
public class Recursion6SubseqOfString {

    public static void subsequences(String str, int idx, String newString/* , HashSet<String> set*/){
        if(idx==str.length()){
            System.out.println(newString);
            return;

            // fot unique
            // if(set.contains(newString)){
            //     return;
            // }else{
            //     System.out.println(newString);
            //     set.add(newString);
            //     return;
            // }
        }
        char currchar = str.charAt(idx);
        //to be add in string
        subsequences(str, idx+1, newString+currchar/* , set*/);
        
        //not to be add in string
        subsequences(str, idx+1, newString/* , set*/);
    }

    public static void main(String args[]){
        String str = "abc";

        // for uniqe subsequences
        // String str = "aaa";
        // HashSet<String> set = new HashSet<>();

        subsequences(str, 0, ""/*, set*/);
    }
}