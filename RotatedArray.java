package DSA.BinarySearch;

public class RotatedArray {
    public static void main(String[] args) {
        int[] arr = {3,4,5,6,7,8,9,-4,-3,-2,-1,0,1,2};
        int low =0;
        int high = arr.length-1;
        int pivot =0;
        int idx=0;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]){
                pivot=arr[mid];
                idx = mid;
                break;
            }else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]){
                low = mid+1;
            }else if(arr[mid]<arr[mid-1] && arr[mid]<arr[mid+1]){
                high = mid-1;
            }
        }
        System.out.println(pivot);

        low=0;high=arr.length-1;
         int x =0;
        int target = 0;
        boolean flag = false;
        while(low<=idx){
            int mid = low +(idx-low)/2;
            if(arr[mid]== target){
                flag = true;

                break;
            }else if(arr[mid]>arr[mid-1]){
                low = mid+1;
            }else{
                idx = mid-1;
            }
        }
        if (flag==false) {
            System.out.println("TArget not found;");
        }else{
            low=0;high=arr.length-1;
       
            // int x =0;
        while(low<=idx){
            int mid = low +(idx-low)/2;
            if(arr[mid]== target){
               x=mid;
                break;
            }else if(arr[mid]>arr[mid-1]){
                low = mid+1;
            }else{
                idx = mid-1;
            }
        }
         System.out.println(x);
        }

        flag = false;
        while(idx<=high){
            int mid = idx +(high-idx)/2;
            if(arr[mid]== target){
                flag = true;
                break;
            }else if(arr[mid]>arr[mid-1]){
                idx = mid+1;
            }else{
                high = mid-1;
            }
        }
        if (flag==false) {
            System.out.println("TArget not found;");
        }else{
            low=0;high=arr.length-1;
       
            // int x =0;
        while(low<=idx){
            int mid = idx +(high-idx)/2;
            if(arr[mid]== target){
               x=mid;
                break;
            }else if(arr[mid]>arr[mid-1]){
                idx = mid+1;
            }else{
                high = mid-1;
            }
        }
         System.out.println(x);
        }
       
    }
}
