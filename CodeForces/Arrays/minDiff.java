package CodeForces.Arrays;
import java.util.*;
public class minDiff{
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                int n = sc.nextInt();
                int[] arr = new int[n];
                for(int i=0; i<n; i++) {
                    arr[i] = sc.nextInt();
                }
                Arrays.sort(arr);
                
                int minDiff = Integer.MAX_VALUE;
                for(int i=1; i<n; i++) {
                    int diff = arr[i] - arr[i-1];

                    minDiff = Math.min(minDiff, diff);
                }
                System.out.println(minDiff);
            }
        }
    }

    // public static void main(String[] args) {
    //     // int[] arr = {2,}
    //     int n = 
    //     int[] arr = new int[arr.length];
    //     minimum(arr);
    // }
}