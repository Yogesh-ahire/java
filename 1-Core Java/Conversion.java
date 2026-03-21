import java.util.*;

public class Conversion {

    static int decToBinari(int decNum){
        
        int ans=0,pow=1;

        while(decNum>0){
            int rem = decNum%2;//int rem = decNum%10
            decNum/=2;//decNum/=10
            ans += (rem * pow);
            pow*=10;//pow*=2
        }

        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int decNum = sc.nextInt();
        System.out.println(decToBinari(decNum));
    }
}
