package Hot200;

import java.util.Scanner;

public class OptimizeTest {
    public static final Optimize optimize = new Optimize();
    public static void main(String[] args) {
        findKthLargestTest();
    }
    public static void findKthLargestTest(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        int kthLargest = optimize.findKthLargest(arr, k);
        System.out.println(kthLargest);
    }
}
