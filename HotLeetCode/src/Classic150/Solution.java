package Classic150;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Solution {
    /**
     * 合并两个有序数组
     * nums2合并到nums1
     * @param nums1
     * @param m
     * @param nums2
     * @param n
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int len=m+n;
        int p1=m-1;
        int p2=n-1;
        for(int i=len-1;i>=0;i--){
            if(p1<0){
                nums1[i]=nums2[p2--];
                continue;
            }
            if(p2<0){
                nums1[i]=nums1[p1--];
                continue;
            }
            if(nums1[p1]>nums2[p2]){
                nums1[i]=nums1[p1--];
            }else {
                nums1[i]=nums2[p2--];
            }
        }
    }

    /**
     * 移除元素
     * 原地移除
     * @param nums
     * @param val
     * @return
     */
    public int removeElement(int[] nums, int val) {
        int slow=0;
        for(int fast=0;fast<nums.length;fast++){
            if(nums[fast]!=val){
                nums[slow++]=nums[fast];
            }
        }
        return slow;
    }

    /**
     * 删除有序数组中的重复项
     * @param nums
     * @return
     */
    public int removeDuplicates(int[] nums) {
        int slow=0;
        for(int fast=1;fast<nums.length;fast++){
            if(nums[slow]!=nums[fast]){
                nums[++slow]=nums[fast];
            }
        }
        return slow+1;
    }

    /**
     * 删除有序数组中的重复项2 重复最多两个
     * @param nums
     * @return
     */
    public int removeDuplicates1(int[] nums) {
        int slow=0;
        boolean flag=false;
        for(int fast=1;fast<nums.length;fast++){
            if(nums[slow]==nums[fast]&&!flag){
                nums[++slow]=nums[fast];
                flag=true;
            } else if(nums[slow]!=nums[fast]){
                nums[++slow]=nums[fast];
                flag=false;
            }
        }
//        Arrays.stream(nums).forEach(System.out::println);
        return slow+1;
    }

    /**
     * 多数元素
     * @param nums
     * @return
     */
    public int majorityElement(int[] nums) {
        int num=nums[0];
        int count=0;
        for(int i=1;i<nums.length;i++){
            if(count==0){
                count++;
                num=nums[i];
            }else if(nums[i]==num){
                count++;
            }else {
                count--;
            }
        }
        return num;
    }

    /**
     * 轮转数组
     * 三次翻转
     * @param nums
     * @param k
     */
    public void rotate(int[] nums, int k) {
        int len=nums.length;
        k=k%len;
        reverse(nums,0,len-k-1);
        reverse(nums,len-k,len-1);
        reverse(nums,0,len-1);
//        Arrays.stream(nums).forEach(System.out::println);
    }
    private void reverse(int[] nums, int start, int end) {
        while(start<end){
            int temp=nums[start];
            nums[start++]=nums[end];
            nums[end--]=temp;
        }
    }

    /**
     * 买卖股票的最佳时机
     * @param prices
     * @return
     */
    public int maxProfit(int[] prices) {
        int min=prices[0];
        int maxPro=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<min){
                min=prices[i];
            }
            maxPro=Math.max(maxPro,prices[i]-min);
        }
        return maxPro;
    }

    /**
     * 买卖股票的最佳时机2
     * @param prices
     * @return
     */
    public int maxProfit1(int[] prices) {
        int maxPro=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                maxPro+=prices[i]-prices[i-1];
            }
        }
        return maxPro;
    }

    /**
     * 跳跃游戏
     * 可不可以跳到最后个点 从len-2开始倒序找 i+nums[i] 范围内有可达点则可达
     * @param nums
     * @return
     */
    public boolean canJump(int[] nums) {
        int len=nums.length;
        int maxPosition=0;
        int end=0;
        int step=0;
        for(int i=0;i<len;i++){
            maxPosition=Math.max(maxPosition,i+nums[i]);
            if(i==end){
                end=maxPosition;
                step++;
            }
        }
        return step!=0;
    }
    public int canJump1(int[] nums){
        int len=nums.length;
        int maxPosition=0;
        int end=0;
        int step=0;
        for(int i=0;i<len;i++){
            maxPosition=Math.max(maxPosition,i+nums[i]);
            if(i==end){
                end=maxPosition;
                step++;
            }
        }
        return step;
    }

    /**
     * H指数
     * h篇论文指数大于h
     * @param citations
     * @return
     */
    public int hIndex(int[] citations) {
        if(citations==null||citations.length==0){
            return 0;
        }
        int len=citations.length;
        int[] cnt=new int[len+1];
        for(int i=0;i<len;i++){
            cnt[Math.min(citations[i],len)]++;
        }
        int h=0;
        for(int j=len;;j--){
            h+=cnt[j];
            if(h>=j){
                return j;
            }
        }
    }

    /**
     * 除自身以外乘积
     * @param nums
     * @return
     */
    public int[] productExceptSelf(int[] nums) {
        int[] left=new int[nums.length];
        int right=1;
        left[0]=1;
        for(int i=1;i<nums.length;i++){
            left[i]=left[i-1]*nums[i-1];
        }
        for(int j=nums.length-1;j>=0;j--){
            left[j]=right*left[j];
            right=right*nums[j];
        }
        return left;
    }

    /**
     * 加油站
     * 邮箱无限 gas为加油站的
     * @param gas
     * @param cost
     * @return
     */
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int maxIndex=-1;
        int sum=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<gas.length;i++){
            sum+=gas[i]-cost[i];
            if(sum<0&&sum<min){
                min=sum;
                maxIndex=i;
            }
        }
        return sum<0?-1:(maxIndex+1)%gas.length;
    }

    /**
     * 分发糖果 相邻两个评分更高的会得到更多糖果
     * @param ratings
     * @return
     */
    public int candy(int[] ratings) {
        int len=ratings.length;
        // 初始为1
        int ans=len;
        // 分组遍历
        for(int i=0;i<len;i++){
            // 分组起始点判断 上一组最后一个点 或者 第一个分组
            int start=i>0&&ratings[i]>ratings[i-1]?i-1:i;
            while (i+1<len&&ratings[i]<ratings[i+1]){
                i++;
            }
            int top=i;
            while (i+1<len&&ratings[i]>ratings[i+1]){
                i++;
            }
            int inc=top-start;
            int dec=i-top;
            ans+=(inc*(inc-1)+dec*(dec-1))/2+Math.max(inc,dec);
        }
        return ans;
    }
    public int trap(int[] height) {
        int len=height.length;
        int ans=0;
        int left=0;
        int right=len-1;
        int preMax=0;
        int sufMax=0;
        while(left<right){
            preMax=Math.max(height[left],preMax);
            sufMax=Math.max(height[right],sufMax);
            if(preMax<sufMax){
                ans+=preMax-height[left];
                left++;
            }else{
                ans+=sufMax-height[right];
                right--;
            }
        }
        return ans;
    }
    public int romanToInt(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        int res=0;
        int pre=map.get(s.charAt(0));
        for(int i=1;i<s.length();i++){
            int cur=map.get(s.charAt(i));
            if(cur>pre){
                res-=pre;
            }else {
                res+=pre;
            }
            pre=cur;
        }
        res+=pre;
        return res;
    }
    public String intToRoman(int num) {
        int[] values={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] reps={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<1;i++){

            while(num>=values[i]){
                num-=values[i];
                sb.append(reps[i]);
            }
        }
        return sb.toString();
    }
    public String longestCommonPrefix(String[] strs) {
        if(strs==null||strs.length==0){
            return "";
        }
        String str=strs[0];
        for (String ss : strs) {
            while (!ss.startsWith(str)){
                str=str.substring(0,str.length()-1);
            }
        }
        return str;
    }
    public String reverseWords(String s) {
        String[] words=s.trim().split("\\s+");
        StringBuffer sb=new StringBuffer();
        for(int i= words.length-1;i>0;i--){
            sb.append(words[i]+" ");
        }
        sb.append(words[0]);
        return sb.toString();
    }
    public String convert(String s, int numRows) {
        int n=s.length();
        int r=numRows;
        if(r==1||r>n){
            return s;
        }
        int t=r*2-2;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<r;i++){
            for(int j=0;j<n-i;j+=t){
                sb.append(s.charAt(j+i));
                if(i>0&&i<r-1&&j+t-i<n){
                    sb.append(s.charAt(j+t-i));
                }
            }
        }
        return sb.toString();
    }
    public boolean isPalindrome(String s) {
        s=s.toLowerCase().replaceAll("[^0-9a-z]","");
        StringBuilder sb=new StringBuilder(s);
        String reverse = sb.reverse().toString();
        return s.equals(reverse);
    }
    //
    public boolean isSubsequence(String s, String t) {
        if(s.length()==0){
            return true;
        }
        if(s.length()>t.length()){
            return false;
        }
        int count=0;
        for(int i=0;i<t.length();i++){
            if(s.charAt(count)==t.charAt(i)){
                count++;
            }
            if(count>=s.length()){
                return true;
            }
        }
        return count==s.length();
    }
    public int[] twoSum(int[] numbers, int target) {
        int left=0,right=numbers.length-1;
        while(left<right){
            int sum=numbers[left]+numbers[right];
            if(sum>target){
                right--;
            }else if(sum<target){
                left++;
            }else {
                return  new int[]{left+1,right+1};
            }
        }
        return null;
    }
    public int maxArea(int[] height) {
        int left=0,right=height.length-1;
        int tall=Math.min(height[left],height[right]);
        int ans=tall*(right-left);
        while(left<right){
            while (height[left]<=tall&&left<right){
                left++;
            }
            while (height[right]<=tall&&left<right){
                right--;
            }
            tall=Math.min(height[left],height[right]);
            ans=Math.max(ans,tall*(right-left));
        }
        return ans;
    }
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            if(i==0||(i>0&&nums[i]!=nums[i-1])){
                int left=i+1,right=nums.length-1;
                int target=-nums[i];
                while(left<right){
                    if(nums[left]+nums[right]==target){
                        res.add(Arrays.asList(nums[i],nums[left],nums[right]));
                        while(left<right&&nums[left]==nums[left+1]){
                            left++;
                        }
                        while(left<right&&nums[right]==nums[right-1]){
                            right--;
                        }
                        left++;
                        right--;
                    }else if(left<right&&nums[left]+nums[right]<target){
                        left++;
                    }else {
                        right--;
                    }
                }
            }
        }
        return res;
    }
    // 长度最小的子数组
    // 思路 前缀和+不定长滑动窗口 如果>= left++ else right++
    //
    public int minSubArrayLen(int target, int[] nums) {
        int ans=Integer.MAX_VALUE;
        int sum=0;
        for(int i=0,j=0;j<nums.length;j++){
            sum+=nums[j];
            if (sum>=target){
                while (sum-nums[i]>=target){
                    sum-=nums[i];
                    i++;
                }
                ans=Math.min(ans,j-i+1);
            }
        }
        return ans==Integer.MAX_VALUE?0:ans;
    }
    // 无重复字符的最长子串
    // 滑动窗口
    public int lengthOfLongestSubstring(String s) {
        int len=s.length();
        if(len==0){
            return 0;
        }
        boolean[] vis=new boolean[256];
        int ans=0;
        for(int i=0,j=0;j<len;j++){
            char ch=s.charAt(j);
            while(vis[ch]){
                vis[s.charAt(i)]=false;
                i++;
            }
            vis[ch]=true;
            ans=Math.max(ans,j-i+1);
        }
        return ans;
    }
    // 串联所有单词的子串
    public List<Integer> findSubstring(String s, String[] words) {
        return null;
    }
}
