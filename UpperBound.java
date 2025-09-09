package DSA.BinarySearch;

public class UpperBound {
    public static void main(String[] args) {
         int[] arr = {10,20,30,30,40,50,60,70};
        int target = 30;
        int low =0;
        int high = arr.length-1;
        int lb = arr.length;
        boolean flag = false;
        while(low<=high){
            int idx = (low+high)/2;
            if(arr[idx]>target){
                lb = Math.min(lb, idx);
                high = idx-1;
            }else{
                low =idx+1;
            }
        }
        System.out.println(lb);
    }
        
}
