public class BinarySearch{

    // // time complexity O(logn)
    // public static int getIndex(int []arr, int low, int high, int target ){
        
    //     if(low>high) return -1;
    //     int mid = low + (high-low)/2;

    //     if(arr[mid]==target) return mid;
    //     else if(arr[mid]<target) return getIndex(arr, mid+1, high, target);
    //     else return getIndex(arr, low, mid-1, target);
    // }
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,7,8};
        int target = 8;
        // int index = getIndex(arr, 0, arr.length-1, target);
        // System.out.println(index);

        boolean getelement = false;
        int low = 0;
        int high = arr.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid]==target){
                 System.out.println(mid);
                 getelement = true;
                 break;
            }

            if(arr[mid]<target) low = mid+1;
            else high = mid-1;
        }
        if(!getelement) System.out.println(-1);;
    }
}

//worng code 