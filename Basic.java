package DSA.BinarySearch;

public class Basic {
    public static void main(String[] args) {
        int[]  arr = {10,15,21,34,81,105,180,500,614};
        int target = 614;
        int low = 0;
        int high = arr.length-1;
        boolean flag = false;
        while (low<=high) {
            int mid = (low+high)/2;
            if(arr[mid]>target){
                high=mid-1;
            }else if (arr[mid]<target) {
                low=mid+1;
            }else if (arr[mid]==target) {
                flag = true;
                break;
            }
        }
        if (flag==true) {
            System.out.println("Target is found.");
        }else{
            System.out.println("Target is not found.");
        }
    }
}
