public class Fact {

    static int fact(int n, int facts){
        if(n==0){
            return 1;
        }

       facts = n*fact(n-1, facts);
       System.err.printf("%d\t",n);
         return facts;
    }
    public static void main(String[] args) {

        int n = 6, facts=0;
        // for(int i=n; i>=1;i--){
        //     fact*=i;
        // }
        // System.out.println(fact);

        
        System.out.println( "\n" + fact(n,facts));
    }
}
