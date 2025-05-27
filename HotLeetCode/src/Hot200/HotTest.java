package Hot200;


import java.util.Arrays;
import java.util.Scanner;

public class HotTest {
    public static Solution solution=new Solution();

    public static void main(String[] args) {
//        testfindKthLargest();
//        testQuickSort();
//        testGenNewString();
//        testManacher();
//        testSearch();
//        testPermute();
//        testMaxProfit();
//        testIsValid();
//        testLengthOfLIS();
//        mergeTest();
//        longestRepeatSubStringTest();
//        longestConsecutiveTest();
//        trapTest();
//        longestCommonSubsequenceTest();
        maxAreaTest();
    }
    public static void testfindKthLargest(){
//        Solution solution=new Solution();
        System.out.println(solution.findKthLargest(new int[]{-3, 2, -1, -5, -6, -4}, 2));
    }
    public static void testQuickSort(){
//        Solution solution = new Solution();
        int[] nums=new int[]{5,1,1,2,0,0};
        solution.sortArray(nums);
        System.out.println(Arrays.toString(nums));
    }
    public static void testGenNewString(){
        String s="123124";
        System.out.println(solution.GenNewString(s));
    }
    public static void testManacher(){
        System.out.println(solution.manacher("aab"));
    }
    public static void testSearch(){
        int[] nums=new int[]{1,3};
        int target=0;
        System.out.println(solution.search(nums, target));
    }
    public static void testPermute(){
        Scanner in=new Scanner(System.in);
        int len=in.nextInt();
        int count=0;
        int[] nums=new int[len];
        while (count<len&&in.hasNextInt()){
            nums[count++]=in.nextInt();
        }
        System.out.println(solution.permute(nums));
    }
    public static void testMaxProfit(){
        Scanner in=new Scanner(System.in);
        int len=in.nextInt();
        int[] nums=new int[len];
        int count=0;
        while (count<len&&in.hasNextInt()){
            nums[count++]=in.nextInt();
        }
        System.out.println(solution.maxProfit(nums));
    }
    public static void testIsValid(){
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        while (t>0){
            t--;
            String s = in.next();
            System.out.println(solution.isValid(s));
        }
    }
    public static void testLengthOfLIS(){
        Scanner in=new Scanner(System.in);
        int len=in.nextInt();
        int[] nums=new int[len];
        int count=0;
        while (count<len&&in.hasNextInt()){
            nums[count++]=in.nextInt();
        }
        System.out.println(solution.lengthOfLIS(nums));
    }
    public static void mergeTest(){
        Scanner in=new Scanner(System.in);
        int len=in.nextInt();
        int[][] intervals=new int[len][2];
        for(int i=0;i<len;i++){
            intervals[i][0]=in.nextInt();
            intervals[i][1]=in.nextInt();
        }
        int[][] merge = solution.merge(intervals);
        for (int[] ints : merge) {
            System.out.println(Arrays.toString(ints));
        }
//        System.out.println(Arrays.toString(merge));
    }
    public static void longestRepeatSubStringTest(){
        Scanner in=new Scanner(System.in);
        String s=in.nextLine();
        System.out.println(solution.longestRepeatSubString(s));
    }
    public static void longestConsecutiveTest(){
        Scanner in=new Scanner(System.in);
        int len=in.nextInt();
        int[] nums=new int[len];
        for(int i=0;i<len;i++){
            nums[i]=in.nextInt();
        }
        System.out.println(solution.longestConsecutive(nums));
    }
    public static void trapTest(){
        Scanner in=new Scanner(System.in);
        int len = in.nextInt();
        int[] nums=new int[len];
        for (int i = 0; i < len; i++) {
            nums[i]=in.nextInt();
        }
        System.out.println(solution.trap(nums));
    }
    public static void longestCommonSubsequenceTest(){
        Scanner in=new Scanner(System.in);
        String s1=in.nextLine();
        String s2=in.nextLine();
        int longested = solution.longestCommonSubsequence(s1, s2);
        System.out.println(longested);
    }
    public static void maxAreaTest(){
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        int[] height=new int[t];
        for(int i=0;i<t;i++){
            height[i]=in.nextInt();
        }
        System.out.println(solution.maxArea(height));
    }
}
