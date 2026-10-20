class Solution {

    public long decTOBinary(int decimalNum){
        long ans = 0, pow = 1;
        while(decimalNum>0){
            int rem = decimalNum%2;
            decimalNum/=2;
            ans+=(rem*pow);
            pow*=10;
        }
        return ans;
    }
    
    public boolean isPalindromic(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<s.length()-1;i++){
            sb.append(decTOBinary((int)s.charAt(i))); 
        }
        for(int i = 0; i<sb.length()/2;i++){
            if(sb.charAt(i)!=sb.charAt(sb.length()-1-i)){
                System.out.println(sb);
                return false;
            } 
               
        }
        return true;
    }
}

public class LCCon1 {
    public static void main(String[] args) {
        String s = "ff";
        Solution sl = new Solution();
        boolean result = sl.isPalindromic(s);
        System.out.println(result);
    }
}
