package DSA.BinarySearch;

public class FirstAndLastPosition {
    public static void main(String[] args) {
        int[] arr ={10,10,20,20,20,20,20,30,30,30,40,40};
        int n = arr.length;
        int target = 30;
        int low = 0,high = n-1;
//  To check that the element is present or not..
        boolean flag = false;
        while(low<=high){
            int mid  = low+(high-low)/2;
            if(arr[mid]==target){
                flag=true;
                break;
            }else if(arr[mid]>target){
                high = mid-1;
            }else{
                low = mid+1;
            }
        } 
        if(flag==false) {
            System.out.println("element not found.");
        }else{  
            
            //To found lower bound..
            low = 0;high = n-1;
            int fp = n;
            while (low<=high) {
                int mid = low +(high-low)/2;
                if(arr[mid]>=target){
                    fp = Math.min(fp, mid);
                    high = mid-1;
                }else{
                    low = mid+1;
                }
            }
            System.out.println(fp);

            //To check upper bound..
            low = 0;high = n-1;
            int lp= n;
            while (low<=high) {
                int mid = low +(high-low)/2;
                if(arr[mid]>target){
                    lp = Math.min(lp, mid);
                    high = mid-1;
                }else{
                    low = mid+1;
                }
            }
            System.out.println(lp-1);
        }
    }
}
