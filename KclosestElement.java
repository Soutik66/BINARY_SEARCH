package DSA.BinarySearch;

import java.util.ArrayList;
import java.util.Arrays;

public class KclosestElement {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int x = 3;
        int n = arr.length;
        ArrayList<Integer> a = new ArrayList<>();
        int k =3;
        int lo = 0;
        int hi = arr.length-1;
        int lb = arr.length;
        if (x<=arr[0]) {
            for (int i = 0; i < k; i++) {
               a.add(arr[i]); 
            }
            System.out.println(a);
            return;
        }
        if (x>=arr[n-1]) {
         for (int i = n-k; i <n; i++) {
            a.add(arr[i]);
         }
         System.out.println(a);
         return;
        }
        while (lo<=hi) {
            int mid = lo+(hi-lo)/2;
            if(arr[mid]>=x){
                lb = Math.min(lb, mid);
                hi = mid-1;
            }else{
                lo=mid+1;
            }
        }
        int i = lb-1,j=lb;
         while (k-- > 0) {
            if (i < 0) {
                j++;
            } else if (j >= n) {
                i--;
            } else if (x - arr[i] <= arr[j] - x) {
                i--;
            } else {
                j++;
            }
        }
        for (int idx = i+1; idx < j; idx++) {
            a.add(arr[idx]);
        }
        
        System.out.println(a);
    }
}
