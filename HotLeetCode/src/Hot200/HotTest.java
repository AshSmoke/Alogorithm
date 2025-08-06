package Hot200;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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
//        maxAreaTest();
//        int[] arr = readFromConsole();
//        System.out.println(Arrays.toString(arr));
//        inorderTraversalTest();
//        topKFrequentTest();
//        solveNQueenTest();
        uniquePathsTest();
    }

    public static int[] readFromConsole(){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] str=new String[n];
        for(int i=0;i<n;i++){
            str[i]=sc.next();
        }
        return Arrays.stream(str).mapToInt(s -> s.equals("null") ? -1 : Integer.parseInt(s)).toArray();
    }
    public static int[] convertIntoArr(String[] str){
        return Arrays.stream(str).mapToInt(s -> s.equals("null") ? -1 : Integer.parseInt(s)).toArray();
    }
    public static TreeNode constructBinaryTree(final int[] arr){
        // 构建和原数组相同的树节点列表
        List<TreeNode> treeNodeList = arr.length > 0 ? new ArrayList<>(arr.length) : null;
        TreeNode root = null;
        // 把输入数值数组，先转化为二叉树节点列表
        for(int i  = 0; i < arr.length; i++){
            TreeNode node = null;
            if(arr[i] != -1){//用-1表示null
                node = new TreeNode(arr[i]);
            }
            treeNodeList.add(node);
            if(i == 0){
                root = node;
            }
        }
        //遍历一遍，根据规则左右孩子赋值就可以了
        //注意这里 结束规则是 i * 2 + 1 < arr.length，避免空指针
        //如果i * 2 + 2 < arr.length 是结束条件，那么i * 2 + 1这个符合条件的节点就被忽略掉了
        //例如[2,7,9,-1,1,9,6,-1,-1,10] 这样的一个二叉树,最后的10就会被忽略掉
        for(int i = 0; i * 2 + 1 < arr.length; i++){
            TreeNode node = treeNodeList.get(i);
            if(node != null){
                //线性存储转连式存储关键逻辑
                node.left = treeNodeList.get(2 * i + 1);
                //再次判断下 不忽略任何一个节点
                if(i * 2 + 2 < arr.length)
                    node.right = treeNodeList.get(2 * i + 2);
            }
        }
        return root;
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
    public static void inorderTraversalTest (){
        int[] arr = readFromConsole();
        TreeNode treeNode = constructBinaryTree(arr);
        List<Integer> integers = solution.inorderTraversal(treeNode);
        integers.forEach(System.out::println);
    }
    public static void topKFrequentTest(){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int k=in.nextInt();
        int[] ints = solution.topKFrequent(arr, k);
//        Arrays.stream(ints).forEach(System.out::println);
        System.out.println(Arrays.toString(ints));
    }
    public static void solveNQueenTest(){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        List<List<String>> lists = solution.solveNQueens(n);
        lists.forEach(System.out::println);
    }
    public static void uniquePathsTest(){
        Scanner in=new Scanner(System.in);
        int m=in.nextInt();
        int n=in.nextInt();
        int paths = solution.uniquePaths(m, n);
        System.out.println(paths);
    }
}
