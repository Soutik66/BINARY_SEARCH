package DSA.BinarySearch;

public class FindSmallestDivisior {
    public static void main(String[] args) {
        int[] arr = {44,22,33,11,1};
        int t = 5;
        int mx = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            mx = Math.max(mx, arr[i]);
        }

        int lo = 1;
        int hi = mx;
        int ans = mx;
        while (lo<=hi) {
            int mid = lo+(hi-lo)/2;
            int sum =0;
            for (int i = 0; i < arr.length; i++) {
                if(arr[i]%mid==0) sum += arr[i]/mid;
                else sum += arr[i]/mid+1;
            }
            if(sum<=t){
                ans = mid;
                hi=mid-1;
            }else if(sum>=t){
                lo=mid+1;
            }
            
        }
        System.out.println(ans);
    }
}
