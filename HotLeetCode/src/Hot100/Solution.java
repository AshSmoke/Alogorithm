package Hot100;

import java.util.*;

public class Solution {
    /**
     * 最长连续子序列
     * @param nums
     * @return
     */
    public int longestConsecutive(int[] nums) {
        if(nums == null || nums.length == 0) return 0;
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int longest = 0;
        for (int num : set) {
            if(!set.contains(num-1)) {
                int cur = num;
                int count = 1;
                while (set.contains(cur+count)) {
                    count++;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }

    /**
     * 移动零
     * @param nums
     */
    public void moveZeroes(int[] nums) {
        int slow = 0;
        for(int fast = 0; fast < nums.length; fast++){
            if(nums[fast] != 0){
                nums[slow++] = nums[fast];
            }
        }
        while(slow < nums.length){
            nums[slow++] = 0;
        }
    }

    /**
     * 盛水最大的容器
     * @param height
     * @return
     */
    public int maxArea(int[] height) {
        if(height == null || height.length == 0) return 0;
        int left = 0, right = height.length - 1;
        int tall=Math.min(height[left], height[right]);
        int ans=tall*(right-left);
        while(left<right){
            while (left<right && height[left]<=tall){
                left++;
            }
            while (left<right && height[right]<=tall){
                right--;
            }
            tall=Math.min(height[left], height[right]);
            ans=Math.max(ans, tall*(right-left));
        }
        return ans;
    }

    /**
     *
     * @param nums
     * @return
     */
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        if(nums == null || nums.length == 0) return ans;
        Arrays.sort(nums);
        for(int i=0;i<=nums.length-2;i++){
            if(i==0||(i>0 && nums[i]!=nums[i-1])){
                int left = i+1;
                int right = nums.length-1;
                int target=-nums[i];
                while(left<right){
                    if(left<right&&nums[left]+nums[right]==target) {
                        ans.add(Arrays.asList(nums[i], nums[left], nums[right]));
                        while(left<right && nums[left]==nums[left+1]){
                            left++;
                        }
                        while(left<right && nums[right]==nums[right-1]){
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
        return ans;
    }

    /**
     * 接雨水
     * @param height
     * @return
     */
    public int trap(int[] height) {
        int ans=0;
        Deque<Integer> stack = new ArrayDeque<>();
        int n=height.length;
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && height[stack.peek()]<height[i]){
                int top=stack.pop();
                if(stack.isEmpty()){
                    break;
                }
                int left=stack.peek();
                int currWidth=i-left-1;
                int currHeight=Math.min(height[left],height[i])-height[top];
                ans+=currWidth*currHeight;
            }
            stack.push(i);
        }
        return ans;
    }
    public boolean isValidSudoku(char[][] board) {
        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][][] box = new boolean[3][3][9];
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    continue;
                }
                int x=board[i][j]-'1';
                if(row[i][x]||col[j][x]||box[i/3][j/3][x]){
                    return false;
                }
                row[i][x]=col[j][x]=box[i/3][j/3][x]=true;
            }
        }
        return true;
    }
    
}
