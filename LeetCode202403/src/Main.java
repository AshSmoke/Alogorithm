import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        solution s=new solution();
        //System.out.println(s.interpret("(al)G(al)()()G"));
        //System.out.println(s.minPartitions("32"));
        //int[][] grid={{1,0,1},{0,0,0},{1,0,1}};
        //System.out.println(s.maxDistance(grid));
        //System.out.println(s.removeDuplicates("deeedbbcccbdaa", 3));
        //System.out.println(s.isPossibleDivide(new int[]{1, 2, 3, 3, 4, 4, 5, 6}, 4));
        //System.out.println(s.judgePoint24(new int[]{4, 1, 8, 7}));
        //s.countSubstrings("abada", 'a');
        //System.out.println(s.maximumScore(new int[]{1, 4, 3, 7, 4, 5}, 3));
        //System.out.println(s.chalkReplacer(new int[]{3, 4, 1, 2}, 25));
        //System.out.println(s.distMoney(24, 2));
        //System.out.println(s.slowestKey(new int[]{9, 29, 49, 50}, "cbcd"));
//        System.out.println(s.getSmallestString(5, 73));
        //s.rotate(new int[]{1,2,3,4,5,6,7,8,9},3);
//        System.out.println(s.maxRotateFunction(new int[]{100}));
//        System.out.println(s.findShortestSubArray(new int[]{2, 3, 2, 1, 1}));
//        System.out.println(s.findDisappearedNumbers(new int[]{4,3,2,7,8,2,3,1}));
//        System.out.println(s.firstMissingPositive(new int[]{7,8,9,11,12}));
//        System.out.println(s.findMaxConsecutiveOnes(new int[]{1,0,1,1,0,1}));
//        System.out.println(s.thirdMax(new int[]{2, 2, 3, 1}));
//        System.out.println(s.maxCount(3, 3, new int[][]{{2, 2}, {3, 3}}));
//        System.out.println(s.spiralOrder(new int[][]{{1, 2, 3,4}, {5, 6,7,8}, {9,10,11,12}}).toString());
//        s.matrixReshape(new int[][]{{1,2},{3,4}},1,4);
//        System.out.println(s.temperatureTrend(new int[]{21, 18, 18, 18, 31}, new int[]{34, 32, 16, 16, 17}));
//        s.merge(new int[]{1,2,3,0,0,0},3,new int[]{2,5,6},3);
//        System.out.println(s.removeDuplicates(new int[]{1,1,1,2,2,3}));
//        System.out.println(s.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
//        System.out.println(s.canJump(new int[]{2, 0, 0}));
//        System.out.println(s.jump(new int[]{2, 3, 1, 1, 4}));
//        System.out.println(s.hIndex(new int[]{3, 0, 6, 1, 5}));
//        System.out.println(Arrays.toString(s.productExceptSelf(new int[]{1, 2, 3, 4})));
//        System.out.println(s.pivotIndex(new int[]{1, 7, 3, 6, 5, 6}));
//        System.out.println(s.pivotIndex(new int[]{1, 2,3}));
//        System.out.println(s.pivotIndex(new int[]{2,1,-1}));
//        System.out.println(s.pivotIndex(new int[]{-1,-1,0,0,-1,-1}));
//        System.out.println(s.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
//        System.out.println(s.canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}));
//        System.out.println(s.intToRoman(3749));
//        System.out.println(s.lengthOfLastWord("   fly me   to   the moon  "));
//        System.out.println(s.reverseWords("   fly me   to   the moon  "));
//        System.out.println(s.strStr("leetcode", "leeto"));
//        System.out.println(s.isPalindrome(" "));
//        System.out.println(s.maxVowels("ibpbhixfiouhdljnjfflpapptrxgcomvnb", 33));
//        System.out.println(s.divisorSubstrings(240, 2));
//        System.out.println(s.minimumDifference(new int[]{9, 4, 1, 7}, 2));
//        System.out.println(s.findMaxAverage(new int[]{4,2,1,3,3}, 2));
//        System.out.println(s.numOfSubarrays(new int[]{2, 2, 2, 2, 5, 5, 5, 8}, 3, 4));
//        System.out.println(s.numOfSubarrays(new int[]{11,13,17,23,29,31,7,5,2,3}, 3, 5));
//        int[] averages = s.getAverages(new int[]{7, 4, 3, 9, 1, 8, 5, 2, 6}, 3);
//        System.out.println(Arrays.toString(averages));
//        System.out.println(s.minimumRecolors("WBBWWBBWBW", 7));
//        System.out.println(s.maxSatisfied(new int[]{1, 0, 1, 2, 1, 1, 7, 5}, new int[]{0, 1, 0, 1, 0, 1, 0, 1}, 3));
//        ArrayList<Integer> list = new ArrayList<>();
//        list.add(1);
//        list.add(1);
//        list.add(1);
//        list.add(3);
//        System.out.println(s.maxSum(list, 2, 2));
//        System.out.println(s.maximumSubarraySum(new int[]{1, 5, 4, 2, 9, 9, 9}, 3));
//        System.out.println(s.lengthOfLongestSubstring("bbbbb"));
//        System.out.println(s.longestSubarray(new int[]{0, 1, 1, 1, 0, 1, 1, 0, 1}));
//        System.out.println(s.longestSemiRepetitiveSubstring("52233"));
//        System.out.println(s.totalFruit(new int[]{3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4}));
//        System.out.println(s.minOperations(new int[]{0, 1, 1, 1, 0, 0}));
//        System.out.println(Arrays.toString(s.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8)));
//        System.out.println(s.searchInsert(new int[]{1, 3, 5, 6}, 5));
//        System.out.println(s.smallestRangeI(new int[]{1, 3, 6}, 3));
//        System.out.println(s.smallestRangeI(new int[]{0,10}, 2));
//        System.out.println(s.smallestRangeI(new int[]{1}, 0));
//        System.out.println(s.countCompleteDayPairs(new int[]{12, 12, 30, 24, 24}));
//        System.out.println(s.countCompleteDayPairs(new int[]{72,48,24,3}));
//        System.out.println(s.nextGreatestLetter(new char[]{'c', 'f', 'j'}, 'a'));
//        System.out.println(s.maximumCount(new int[]{-2, -1, -1, 1, 2, 3}));
//        System.out.println(s.maximumCount(new int[]{-3,-2,-1,0,0,1,2}));
//        System.out.println(s.maximumCount(new int[]{5,20,66,1314}));
//        System.out.println(s.findTheDistanceValue(new int[]{1, 4, 2, 3}, new int[]{-4, -3, 6, 10, 20, 30}, 3));
//        System.out.println(s.findTheDistanceValue(new int[]{2,1,100,3}, new int[]{-5,-2,10,-3,7}, 6));
//        System.out.println(Arrays.toString(s.successfulPairs(new int[]{5, 1, 3}, new int[]{1, 2, 3, 4, 5}, 7)));
//        System.out.println(Arrays.toString(s.successfulPairs(new int[]{3,1,2}, new int[]{8,5,8}, 16)));
//        System.out.println(s.combinationSum4(new int[]{1, 2, 3}, 4));
//        System.out.println(s.combinationSum4(new int[]{9}, 3));
//        System.out.println(s.countGoodStrings(3, 3, 1, 1));
//        System.out.println(s.countGoodStrings(2, 3, 1, 2));
//
//        System.out.println(s.deleteAndEarn(new int[]{2, 2, 3, 3, 3, 4}));
//        System.out.println(s.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
//        System.out.println(s.maximumCostSubstring("adaa", "d", new int[]{-1000}));
//        int[] a=new int[]{1,2,3};
//        System.out.println(Arrays.toString(Arrays.copyOf(a, 6)));
//        System.out.println(s.kkConcatenationMaxSum(new int[]{10000,10000,10000,10000,10000,10000,10000,10000,10000,10000}, 100000));
//        int res=(10000*100000)%1_000_000_007;
//        System.out.println(res);
    }




}