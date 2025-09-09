package DSA.BinarySearch;

public class Test {
    public static void main(String[] args) {
        int[] arr = {1};
        int low =0;
        int high = arr.length-1;
        int pivot =0;
        int idx=0;
        while(low<high){
            int mid = low+(high-low)/2;
            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]){
                pivot=arr[mid];
                idx = mid+1;
                break;
            }else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]){
                low = mid+1;
            }else if(arr[mid]<arr[mid-1] && arr[mid]<arr[mid+1]){
                high = mid-1;
            }
        }
        // System.out.println(pivot);

        low=0;high=arr.length-1;
        int x =0;
        int target = 1;
        boolean flag = false;
        while(low<idx){
            int mid = low +(idx-low)/2;
            if(arr[mid]== target){
                flag = true;
                x=mid;
                break;
            }else if(arr[mid]>arr[mid-1]){
                low = mid+1;
            }else{
                idx = mid-1;
            }
        }
        low=0;high=arr.length-1;
        while(idx<high){
            int mid = idx +(high-idx)/2;
            if(arr[mid]== target){
               x=mid;
               flag=true;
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
            System.out.println(x);
        }
        
    }
    
}
