class Q2{
    int reverse(int num){
        int rvs = 0;

        while(num>0){
            rvs = (rvs * 10) + (num % 10);
            num /= 10;
        }
        return rvs;
    }
}


class Q1{
    int add(int ini, int fin){
        int sum = 0;
        for(int i = ini; i<=fin; i+=ini){
            sum += i;
        }
        return sum;
    }
}

public class HumOrCodeInterviewQuestions {
    public static void main(String[] args) {
        // Q1 q1 = new Q1();
        // int sum = q1.add(2,20);
        // System.out.println(sum);

        Q2 q2 = new Q2();
        System.out.println(q2.reverse(1034));
    }
}
