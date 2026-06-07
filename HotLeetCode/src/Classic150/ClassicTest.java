package Classic150;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ClassicTest {
    public static Solution solution = new Solution();
    public static void main(String[] args) {
        minSubArrayLenTest();
    }
    public static void removeElementTest(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int val=sc.nextInt();
        int ans = solution.removeElement(nums, val);
        System.out.println(ans);
    }
    public static void removeDuplicatesTest(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int ans = solution.removeDuplicates1(nums);
        System.out.println(ans);
    }
    public static void rotateTest(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        solution.rotate(nums,k);
    }
    public static void maxProTest(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int ans = solution.maxProfit1(nums);
        System.out.println(ans);
    }
    public static void canJumpTest(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        boolean jump = solution.canJump(nums);
        System.out.println(jump);
    }
    public static void hIndexTest(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int ans = solution.hIndex(nums);
        System.out.println(ans);
    }
    public static void productExceptionTest(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int[] ints = solution.productExceptSelf(nums);
        System.out.println(Arrays.toString(ints));
    }
    public static void canCompleteCircuit() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int[] cost = new int[n];
        for (int i = 0; i < n; i++) {
            cost[i] = sc.nextInt();
        }
        System.out.println(solution.canCompleteCircuit(nums, cost));
    }
    public static void reverseWordsTest(){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String s = solution.reverseWords(str);
        System.out.println(s);
    }
    public static void convertTest(){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int numRows = sc.nextInt();
        String convert = solution.convert(str, numRows);
        System.out.println(convert);
    }
    public static void isPalindromeTest(){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        boolean palindrome = solution.isPalindrome(str);
        System.out.println(palindrome);
    }
    public static void isSubsequenceTest(){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String t = sc.nextLine();
        boolean subsequence = solution.isSubsequence(s, t);
        System.out.println(subsequence);
    }
    public static void threeSumTest(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println(n);
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        List<List<Integer>> lists = solution.threeSum(nums);
        lists.forEach(list -> {
            list.forEach(System.out::println);
        });
    }
    public static void minSubArrayLenTest() {
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int len = solution.minSubArrayLen(target, nums);
        System.out.println(len);
    }
}
