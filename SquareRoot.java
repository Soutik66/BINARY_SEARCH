package DSA.BinarySearch;

import java.util.Scanner;

public class SquareRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
       
        long sqrt = 0;
        long low=0,high=num;
        boolean flag = false;
        while (low<=high) {
            long mid = low+(high-low)/2;
            if( mid*mid == num){
                sqrt = mid;
                flag = true;
                break;
            }else if(mid*mid > num) {
                high = mid-1;
            }else if(mid*mid < num){
                low =mid +1;
            }
        }
        if (flag == true) {
            System.out.println(sqrt);
        }else{
            System.out.println(high);
        }
    }
}
