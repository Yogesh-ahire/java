public class MaxSubArrSum{

    public static void printSubArr(int arr[]){
        for(int i = 0; i<arr.length; i++){
            for(int j = i; j<arr.length; j++){
                System.out.print("(");
                for(int k = i; k<=j; k++){
                    System.out.print(arr[k] + ", ");
                }
                System.out.print("), ");
            }
            System.out.println();
        }
    }

    // approch 1
    public static int bruteForce(int arr[]){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for(int i = 0; i<arr.length; i++){
            for(int j = i; j<arr.length; j++){
                currSum = 0;
                for(int k = i; k<=j; k++){
                    currSum += arr[k];
                }
                if(maxSum<currSum){
                    maxSum = currSum;
                }
            }
        }

        return maxSum;
    }


    // approch 2
    public static int prefixSum(int arr[]){
        /*
        calculate prefix sum array that is sum of the current num with all its prefix from original array 
         IN  : 1 | -2 | 6 | -1 | 3
         PS  : 1 | -1 | 5 | 4  | 7

         currSum = i == 0? preSum[j] : preSum[j] - preSum[i-1];
         first loop : i = 0, j = i, MS = 0
         CS: 1 | -1 | 5 | 4 | 7
         MS: 1 | 1 | 5 | 4 | 7 

         first loop : i = 1, j = i, MS = 7  
         CS: -2 | 4 | 3 | 6 
         MS: 7 | 7 |  7 | 7

         third loop : i = 2, j = i, MS = 7  
         CS: 6 | 5 | 8 
         MS: 7 | 7 | 8 

         third loop : i = 3, j = i, MS = 8  
         CS: -1 | 2 
         MS: 8 | 8 

         third loop : i = 4, j = i, MS = 8  
         CS: 3 
         MS: 8

         maxSum = 8

        */   
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        int preSum[] = new int[arr.length];
        preSum[0]= arr[0];
        for(int i = 1; i<arr.length;i++){
            preSum[i] = arr[i] + preSum[i-1]; 
        }

        for(int i = 0; i<arr.length; i++){
            for(int j = i; j<arr.length; j++){
                currSum = i == 0? preSum[j] : preSum[j] - preSum[i-1];
                if(maxSum<currSum){
                    maxSum = currSum;
                }
            }
        }

        return maxSum;
    }

    // approch 3
    public static int kadansAlgo(int arr[]){

        /*
        kadanes also is simple let think the sum of any small positive number and big negative number 
        it will alswas neagative so any condition occurs where current sum is in negative 
        just start caculating current sum again so at any state start calculating current sum again 
        the subArray is the from last time CS change and get larget MS in below example it is from 6 to 3
        initials CS = 0; MS = -infinite (assume)
        IN  : 1 | -2 | 6 | -1 | 3
        ifCS: - | -  | 0 | - | -
        CS  : 1 | -1 | 6 | 5 | 8
        MS  : 1 | 1  | 6 | 6 | 8
        */

        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for(int n: arr){
           if(currSum<0) currSum = 0;
           currSum += n;
           if(currSum>maxSum) maxSum = currSum;
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int arr[] = {1, -2, 6, -1, 3};
        printSubArr(arr);
        System.out.println("Brute Force: " + bruteForce(arr));
        System.out.println("Prefix Sum: " + prefixSum(arr));
        System.out.println("Kadanes Algorithm: " + kadansAlgo(arr));

    }
}