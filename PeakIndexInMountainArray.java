package DSA.BinarySearch;

public class PeakIndexInMountainArray {
    public static void main(String[] args) {
        int[] arr = {0,2,1,0};
        int n = arr.length;
        
        int low =1,high=n-2;
        int x = 0;
         while (low<=high) {
            int mid = (low+high)/2;
            if(arr[mid]>arr[mid+1] && arr[mid]>arr[mid-1]){
               x = mid;
            }else if (arr[mid]<arr[mid-1] && arr[mid]>arr[mid+1]) {
                high = mid-1;
            }else if (arr[mid]<arr[mid+1] && arr[mid]>arr[mid-1]) {
               low = mid+1; 
            }

        }
    }
}
