import Solution.SegmentTree;

class Solution {
    
    class SegmentTree {
        int maxlen;
        char leftchar;
        char rightchar;
        int sufflen;
        int prelen;

        public SegmentTree(char c) {
            this.maxlen = 1;
            this.leftchar = c;
            this.rightchar = c;
            this.sufflen = 1;
            this.prelen = 1;
        }
    
        SegmentTree tree[];

        public static void buildSegmentTree(String s, SegmentTree node, int start, int end) {
            if (start == end) {
                tree[node] = new SegmentTree(s.charAt(start));
            }
        }
    }

    

    public static int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {
        return new int [3];
    }

}

public class  LC2213{
    public static void main(String[] args) {
        String s = "abyzz";
        String queryCharacters = "aa";
        int[] queryIndices = { 2, 1 };
        Solution obj = new Solution();
        obj.longestRepeating(s, queryCharacters, queryIndices);

        

    }
}

// approch 1 using basic ligic and loops but takes 10^10 time which is not
// accepeted in LC
// class Solution {
// public int[] longestRepeating(String s, String queryCharacters, int[]
// queryIndices) {
// int result[] = new int[queryIndices.length];
// for(int i = 0; i<queryIndices.length; i++){
// int idx = queryIndices[i];
// s = s.substring(0,idx) + queryCharacters.charAt(i) + s.substring(idx+1);
// int maxlength = 0;
// int initial = 0;
// for(int j = 0; j<s.length(); j++){
// if(s.charAt(initial) == s.charAt(j)){
// result[i] = Math.max(result[i], ++maxlength);
// }else{
// initial = j;
// maxlength = 1;
// }
// }
// }
// return result;
// }
// }

// public class LC2213 {
// public static void main(String[] args) {
// Solution s = new Solution();
// int arr[] = s.longestRepeating("abyzz", "aa", new int[] {2,1});
// for (int i : arr) {
// System.out.println(i);
// }

// }
// }
