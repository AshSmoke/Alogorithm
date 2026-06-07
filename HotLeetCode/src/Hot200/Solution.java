package Hot200;

import java.util.*;

import Hot200.ListNode;
import com.sun.org.apache.xerces.internal.impl.xpath.regex.REUtil;
import sun.net.www.content.text.Generic;
import sun.util.resources.cldr.xh.CurrencyNames_xh;


public class Solution {
    /**
     * 3. 无重复字符的最长子串
     * 滑动窗口
     * todo： 滴滴面试要求：不能使用Hashmap
     */
    public int lengthOfLongestSubstring(String s){
        Map<Character,Integer> map=new HashMap<>();
        int max=0;
        for(int i=0,j=0;j<s.length();j++){
            if(map.containsKey(s.charAt(j))){
                int index=map.get(s.charAt(j));
                while (i<=index){
                    map.remove(s.charAt(i));
                    i++;
                }
                map.put(s.charAt(j),j);
            }else {
                map.put(s.charAt(j),j);
                max=Math.max(max,j-i+1);
            }
        }
        return max;
    }

    /**
     * 206. 反转链表
     */
    public ListNode reverseList(ListNode head) {
        ListNode pre=null;
        ListNode cur=head;
        while (cur!=null){
            ListNode nextNode=cur.next;
            cur.next=pre;
            pre=cur;
            cur=nextNode;
        }
        return pre;
    }

    /**
     * 215. 数组中的第K个最大元素
     * 堆排序或者使用优先队列
     * @param nums
     * @param k
     * @return
     */
    public int findKthLargest(int[] nums, int k) {
        HeapSort(nums);
        return nums[nums.length-k];
    }
    // 父节点大于子节点 如发生交换向下维护三角
    private void BigHeapGen(int[] arr,int len,int father){
        int largest=father;
        int left=father*2+1;
        int right=father*2+2;
        if(left<len&&arr[left]>arr[largest]){
            largest=left;
        }
        if(right<len&&arr[right]>arr[largest]){
            largest=right;
        }
        //发生了交换
        if(largest!=father){
            int temp=arr[father];
            arr[father]=arr[largest];
            arr[largest]=temp;
            BigHeapGen(arr,len,largest);
        }
    }
    private void HeapSort(int[] arr){
        int len=arr.length;
        // 以所有非叶子节点 为起点 维护大根 由下到上 避免重复交换 最后的arr[0] 就是最大值
        for(int i=len/2;i>=0;i--){
            BigHeapGen(arr,len,i);
        }
        // 重复维护 最大根
        for(int i=len-1;i>=0;i--){
            int temp=arr[0];
            arr[0]=arr[i];
            arr[i]=temp;
            BigHeapGen(arr,i,0);
        }
    }

    /**
     * 25. K 个一组翻转链表
     * @param head
     * @param k
     * @return
     */
    public ListNode reverseKGroup(ListNode head, int k) {
        int n=0;
        //1.统计节点数目
        for (ListNode cur=head;cur!=null;cur=cur.next){
            n++;
        }
        //2.为了填补反转规律 新增哨兵节点和pre节点
        ListNode dummy=new ListNode(0,head);
        ListNode p0=dummy;
        ListNode pre=null;
        ListNode cur=head;
        for(;n>=k;n-=k){
            //3.分组翻转
            for(int i=0;i<k;i++){
                ListNode nexNode=cur.next;
                cur.next=pre;
                pre=cur;
                cur=nexNode;
            }
            //4.翻转后哨兵节点处理
            ListNode nextP0=p0.next;
            p0.next.next=cur;
            p0.next=pre;
            p0=nextP0;
        }
        return dummy.next;
    }

    /**
     * 15. 三数之和
     * 双指针排序后优化
     * @param nums
     * @return
     */
    public List<List<Integer>> threeSum(int[] nums) {
        int len= nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<len;i++){
            if(i>0&&nums[i]==nums[i-1]){
                continue;
            }
            int k=len-1;
            int target=-nums[i];
            for(int j=i+1;j<len;j++){
                if(j>i+1&&nums[j]==nums[j-1]){
                    continue;
                }
                while (j<k&&nums[j]+nums[k]>target){
                    k--;
                }
                if(j==k){
                    break;
                }
                if(nums[j]+nums[k]==target){
                    List<Integer> list=new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[k]);
                    ans.add(list);
                }
            }
        }
        return ans;
    }

    /**
     * 53. 最大子数组和
     * @param nums
     * @return
     */
    public int maxSubArray(int[] nums) {
        int[] dp=new int[nums.length];
        dp[0]=nums[0];
        int ans=dp[0];
        for(int i=1;i<nums.length;i++){
            dp[i]=Math.max(dp[i-1]+nums[i],nums[i]);
            ans=Math.max(dp[i], ans);
        }
        return ans;
    }
    /**
     * 快速排序
     */
    public int[] sortArray(int[] nums) {
        quickSort1(nums,0,nums.length-1);
        return nums;
    }

    /**
     * 霍尔单趟生成
     * @param nums
     * @param left
     * @param right
     * @return
     */
    private int partSort(int[] nums, int left,int right){
        int key=left;
        while (left<right){
            while (left<right&&nums[right]>=nums[key]){
                right--;
            }
            while (left<right&&nums[left]<=nums[key]){
                left++;
            }
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
        }
        int temp=nums[left];
        nums[left]=nums[key];
        nums[key]=temp;
        key=left;
        return key;
    }

    /**
     * 前后指针法
     * @param nums
     * @param left
     * @param right
     */
    private int partSort1(int[] nums,int left,int right){
        int pre=left;
        int cur=left+1;
        int key=left;
        while (cur<=right){
            while (nums[cur]<=nums[key]&&++pre!=cur){
                int temp=nums[cur];
                nums[cur]=nums[pre];
                nums[pre]=temp;
            }
            cur++;
        }
        int temp=nums[pre];
        nums[pre]=nums[key];
        nums[key]=temp;
        key=pre;
        return key;
    }

    private void quickSort(int[] nums,int begin,int end){
        if(begin>=end){
            return;
        }
        int key=partSort1(nums,begin,end);
        quickSort(nums,begin,key-1);
        quickSort(nums,key+1,end);
    }
    /**
     * 三路划分法递归版
     */
    private void quickSort1(int[] nums,int begin,int end){
        if(begin>=end){
            return;
        }
        int left=begin;
        int right=end;
        int key=nums[left];
        int cur=left+1;
        while (cur<=right){
            if(nums[cur]>key){
                int temp=nums[cur];
                nums[cur]=nums[right];
                nums[right]=temp;
                right--;
            }else if(nums[cur]<key){
                int temp=nums[cur];
                nums[cur]=nums[left];
                nums[left]=temp;
                left++;
                cur++;
            }else {
                cur++;
            }
        }
        quickSort1(nums,begin,left-1);
        quickSort1(nums,right+1,end);
    }
    /**
     * 三路划分法递推版
     */
    /**
     * 21. 合并两个有序链表
     * @param list1
     * @param list2
     * @return
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head=new ListNode(0,null);
        ListNode pre=head;
        while (list1!=null&&list2!=null){
            if(list1.val<=list2.val){
                pre.next=list1;
                list1=list1.next;
            }else {
                pre.next=list2;
                list2=list2.next;
            }
            pre=pre.next;
        }
        pre.next=list1==null?list2:list1;
        return head.next;
    }
    public String GenNewString(String s){
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        for(int i=0;i<s.length();i++){
            sb.append(s.charAt(i)).append("#");
        }
        return sb.toString();
    }
    public String manacher(String s){
        String str = GenNewString(s);
        int ans=0;
        int[] r=new int[str.length()];
        int cur=0;
        int maxIndex=0;
        for(int i=1;i<str.length()-1;i++){
            //优化判断
            if(cur+r[cur]>i){
                r[i]=Math.min(r[2*cur-i],cur+r[cur]-i);
            }
            //暴力扩展
            //处理边界
            while (i-r[i]>=0&&i+r[i]<str.length()&&str.charAt(i-r[i])==str.charAt(i+r[i])){
                r[i]++;
            }
            r[i]--;
            //超出区间右侧边界更新区间中心
            if(i+r[i]>cur+r[cur]){
                cur=i;
            }
            if(ans<r[i]){
                ans=r[i];
                maxIndex=i;
            }
        }
        int begin=(maxIndex-ans)/2;
        int end=begin+ans;
        String ansStr=s.substring(begin,end);
        return ansStr;
    }

    /**
     * 最长回文子串
     * @param s
     * @return
     */
    public String longestPalindrome(String s) {
        return manacher(s);
    }

    /**
     * 102. 二叉树的层序遍历
     * @param root
     * @return
     */
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<TreeNode> queue=new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()){
            List<Integer> list=new ArrayList<>();
            int size = queue.size();
            for(int i=1;i<=size;i++){
                TreeNode treeNode = queue.poll();
                list.add(treeNode.val);
                if(treeNode.left!=null){
                    queue.offer(treeNode.left);
                }
                if (treeNode.right!=null){
                    queue.offer(treeNode.right);
                }
            }
            ans.add(list);
        }
        return ans;
    }
    /**
     * 两数之和
     */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer>hashtable=new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if(hashtable.containsKey(target-nums[i])){
                return new int[]{hashtable.get(target-nums[i]),i};
            }
            hashtable.put(nums[i],i);
        }
        return new int[0];
    }
    private void dfs(char[][] grid,int x,int y){
        int m=grid.length;
        int n=grid[0].length;
        if(x<0||y<0||x>=m||y>=n||grid[x][y]=='0'){
            return;
        }
        grid[x][y]='0';
        int[] xdis=new int[]{1,-1,0,0};
        int[] ydis=new int[]{0,0,1,-1};
        for(int i=0;i<4;i++){
            int newX=x+xdis[i];
            int newY=y+ydis[i];
            dfs(grid,newX,newY);
        }
    }

    /**
     * 200. 岛屿数量
     * @param grid
     * @return
     */
    public int numIslands(char[][] grid) {
        if(grid==null||grid.length==0){
            return 0;
        }
        int m=grid.length;
        int n=grid[0].length;
        int count=0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j]=='1'){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }

    /**
     * 33. 搜索旋转排序数组
     * 分组二分查找
     * @param nums
     * @param target
     * @return
     */
    public int search(int[] nums, int target) {
        if(nums.length==1){
            return nums[0]==target?0:-1;
        }
        int left=0,right=nums.length-1;
        while (left<=right){
            int mid=(left+right)>>1;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[0]<=nums[mid]){
                if(nums[0]<=target&&target<nums[mid]){
                    right=mid-1;
                }else {
                    left=mid+1;
                }
            }else {
                if(nums[mid]<target&&target<=nums[nums.length-1]){
                    left=mid+1;
                }else {
                    right=mid-1;
                }
            }
        }
        return -1;
    }

    /**
     * 全排列
     * 递归加回溯
     * @param nums
     * @return
     */
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> res=new ArrayList<>();
        int len=nums.length;
        for (int num : nums) {
            res.add(num);
        }
        backtrack(res,ans,0,len);
        return ans;
    }
    private void backtrack(List<Integer> res,List<List<Integer>> ans,int first,int len){
        if(first==len){
            ans.add(new ArrayList<>(res));
        }
        for(int i=first;i<len;i++){
            Collections.swap(res,first,i);
            backtrack(res,ans,first+1,len);
            Collections.swap(res,first,i);
        }
    }

    /**
     *
     121. 买卖股票的最佳时机
     * @param prices
     * @return
     */
    public int maxProfit(int[] prices) {
        int min=Integer.MAX_VALUE;
        int maxPro=0;
        for(int i=0;i<prices.length;i++){
            if(prices[i]<min){
                min=prices[i];
            }else if(prices[i]-min>maxPro){
                maxPro=prices[i]-min;
            }
        }
        return maxPro;
    }

    /**
     20. 有效的括号
     stack
     * @param s
     * @return
     */
    public boolean isValid(String s) {
        int len=s.length();
        if(len%2==1){
            return false;
        }
        Deque stack=new LinkedList();
        Map<Character,Character> map=new HashMap<>();
        map.put(')','(');
        map.put(']','[');
        map.put('}','{');
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                if(stack.isEmpty()||stack.peek()!=map.get(ch)){
                    return false;
                }
                stack.pop();
            }else {
                stack.push(ch);
            }
        }
        return stack.isEmpty();
    }

    /**
     * 141. 环形链表
     * @param head
     * @return
     */
    public boolean hasCycle(ListNode head) {
        if(head==null||head.next==null){
            return false;
        }
        ListNode fast=head.next;
        ListNode slow=head;
        while (fast!=slow){
            if(fast==null||fast.next==null){
                return false;
            }
            fast=fast.next.next;
            slow=slow.next;
        }
        return true;
    }

    /**
     * 翻转链表2
     * @param head
     * @param left
     * @param right
     * @return
     */
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy=new ListNode(0,head);
        ListNode p0=dummy;
        for (int i=0;i<left-1;i++){
            p0=p0.next;
        }
        ListNode pre=null;
        ListNode cur=p0.next;
        for(int i=0;i<right-left;i++){
            ListNode nxt=cur.next;
            cur.next=pre;
            pre=cur;
            cur=nxt;
        }
        p0.next.next=cur;
        p0.next=pre;
        return dummy.next;
    }

    /**
     * 23. 合并 K 个升序链表
     * @param lists
     * @return
     */
    public PriorityQueue<Status> queue=new PriorityQueue<Status>();
    public ListNode mergeKLists(ListNode[] lists) {
        for (ListNode node : lists) {
            if(node!=null){
                queue.offer(new Status(node.val,node));
            }
        }
        ListNode head=new ListNode(0);
        ListNode trail=head;
        while (!queue.isEmpty()){
            Status temp=queue.poll();
            trail.next=temp.ptr;
            trail=trail.next;
            if(temp.ptr.next!=null){
                queue.offer(new Status(temp.ptr.next.val,temp.ptr.next));
            }
        }
        return head.next;
//        return merge(lists,0,lists.length-1);
    }
    /**
     * 优先队列status
     */
    public class Status implements Comparable<Status>{
        int val;
        ListNode ptr;
        Status(int val,ListNode ptr){
            this.val=val;
            this.ptr=ptr;
        }
        @Override
        public int compareTo(Status status) {
            return this.val-status.val;
        }
    }
    /**
     * 分治法 调用合并两个链表
     */
    public ListNode merge(ListNode[] lists,int left,int right){
        if(left==right){
            return lists[left];
        }
        if(left>right){
            return null;
        }
        int mid=(left+right)>>1;
        return mergeTwoLists(merge(lists,left,mid),merge(lists,mid+1,right));
    }

    /**
     * 300. 最长递增子序列
     * @param nums
     * @return
     */
    public int lengthOfLIS(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        int[] dp=new int[nums.length];
        dp[0]=1;
        int ans=1;
        for(int i=1;i< dp.length;i++){
            dp[i]=1;
            for(int j=0;j<i;j++){
                if(nums[i]>nums[j]){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                }
            }
            ans=Math.max(ans,dp[i]);
        }
        return ans;
    }
    public String addStrings(String num1, String num2) {
        int i=num1.length()-1;
        int j=num2.length()-1;
        int add=0;
        StringBuilder sb=new StringBuilder();
        while (i>=0||j>=0||add!=0){
            int x=i>=0?num1.charAt(i)-'0':0;
            int y=j>=0?num2.charAt(j)-'0':0;
            int res=x+y+add;
            sb.append(res%10);
            add=res/10;
            i--;
            j--;
        }
        sb.reverse();
        return sb.toString();
    }

    /**
     * 160 相交链表
     * @param headA
     * @param headB
     * @return
     */
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        //方法1 利用hashset
//        Set<ListNode> set=new HashSet<>();
//        ListNode temp=headA;
//        while (temp!=null){
//            set.add(temp);
//            temp=temp.next;
//        }
//        temp=headB;
//        while (temp!=null){
//            if (set.contains(temp)) {
//                return temp;
//            }
//            temp=temp.next;
//        }
//        return null;
        //方法2 双指针
        if (headA == null || headB == null) {
            return null;
        }
        ListNode pA = headA, pB = headB;
        while (pA != pB) {
            pA = pA == null ? headB : pA.next;
            pB = pB == null ? headA : pB.next;
        }
        return pA;
    }

    /**
     * 先快慢指针找到中间节点 后半段头插法翻转链表
     * @param head
     */
    public void reorderList(ListNode head) {
        if (head==null){
            return;
        }
        ListNode mid=middleNode(head);
        ListNode leftPart=head;
        ListNode rightPart=mid.next;
        mid.next=null;
        rightPart=reverseList1(rightPart);
        mergeList(leftPart,rightPart);
    }
    //快慢指针
    public ListNode middleNode(ListNode head){
        ListNode fast=head;
        ListNode slow=head;
        while (fast.next!=null&&fast.next.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }
    //翻转链表
    public ListNode reverseList1(ListNode head){
        ListNode pre=null;
        ListNode cur=head;
        while (cur!=null){
            ListNode nxt=cur.next;
            cur.next=pre;
            pre=cur;
            cur=nxt;
        }
        return pre;
    }
    //合并链表
    public void mergeList(ListNode leftPart,ListNode rightPart){
        ListNode leftTemp;
        ListNode rightTemp;
        while (leftPart!=null&&rightPart!=null){
            leftTemp=leftPart.next;
            rightTemp=rightPart.next;

            leftPart.next=rightPart;
            leftPart=leftTemp;

            rightPart.next=leftPart;
            rightPart=rightTemp;
        }
    }

    /**
     * 合并区间
     * @param intervals
     * @return
     */
    public int[][] merge(int[][] intervals) {
        if(intervals.length==0){
            return new int[0][2];
        }
        Arrays.sort(intervals, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[0]-o2[0];
            }
        });
        List<int[]> merged=new ArrayList<>();
        for(int i=0;i<intervals.length;i++){
            int left=intervals[i][0];
            int right=intervals[i][1];
            if(merged.size()==0||merged.get(merged.size()-1)[1]<left){
                merged.add(new int[]{left,right});
            }else {
                merged.get(merged.size()-1)[1]=Math.max(merged.get(merged.size()-1)[1],right);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
    /**
     * 接雨水
     */
    /**
     * 最长重复子串
     */
    public int search(int len,int n,String s){
        HashSet<String> set=new HashSet<>();
        String temp;
        for(int start=0;start<n-len+1;start++){
            temp=s.substring(start,start+len);
            if(set.contains(temp)){
                return start;
            }
            set.add(temp);
        }
        return -1;
    }
    public int longestRepeatSubString(String s){
        int n=s.length();
        int left=1,right=n;
        int len;
        while (left<=right){
            len=left+(right-left)/2;
            if(search(len,n,s)!=-1){
                left=len+1;
            }else {
                right=len-1;
            }
        }
        return left-1;
    }
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet();
        for (int num : nums) {
            set.add(num);
        }
        int longestStreak=0;
        for (Integer num : set) {
            if(!set.contains(num-1)){
                int curNum=num;
                int curStreak=1;
                while (set.contains(curNum+1)){
                    curNum=curNum+1;
                    curStreak=curStreak+1;
                }
                longestStreak=Math.max(longestStreak,curStreak);
            }
        }
        return longestStreak;
    }
    public int trap(int[] height){
        int length = height.length;
        int[] leftMax=new int[length];
        int[] rightMax=new int[length];
        leftMax[0]=height[0];
        rightMax[length-1]=height[length-1];
        for(int i=1;i<length;i++){
            leftMax[i]=Math.max(leftMax[i-1],height[i]);
        }
        for(int i=length-2;i>=0;i--){
            rightMax[i]=Math.max(rightMax[i+1],height[i]);
        }
        int ans=0;
        for(int i=0;i<length;i++){
            ans+=Math.min(leftMax[i],rightMax[i])-height[i];
        }
        return ans;
    }
    public ListNode detectCycle(ListNode head) {
        if(head==null){
            return null;
        }
        ListNode fast=head;
        ListNode slow=head;
        while (fast!=null){
            slow=slow.next;
            if(fast.next!=null){
                fast=fast.next.next;
            }else {
                return null;
            }
            if(fast==slow){
                ListNode ptr=head;
                while (ptr!=slow){
                    ptr=ptr.next;
                    slow=slow.next;
                }
                return ptr;
            }
        }
        return null;
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int m=text1.length();
        int n=text2.length();
        int[][] dp=new int[m+1][n+1];
        int[][] path=new int[m+1][n+1];
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(text1.charAt(i-1)==text2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1]+1;
                    path[i][j]=1;
                }else if(dp[i-1][j]>=dp[i][j-1]){
                    dp[i][j]=dp[i-1][j];
                    path[i][j]=2;
                }else {
                    dp[i][j]=dp[i][j-1];
                    path[i][j]=3;
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        int i=m,j=n;
        while (i>0&&j>0){
            if(path[i][j]==1){
                sb.insert(0,text1.charAt(i-1));
                i--;
                j--;
            }else if(path[i][j]==2){
                i--;
            }else {
                j--;
            }
        }
//        System.out.println(sb.toString());
        return sb.length();
    }
    public int maxArea(int[] height) {
        int ans=0;
        int len= height.length;
        for(int i=0,j=len-1;i<j;){
            ans=Math.max(ans,(j-i)*Math.min(height[i],height[j]));
            if(height[i]<=height[j]){
                i++;
            }else{
                j--;
            }
        }
        return ans;
    }
    public int minWeights(int[] nums){
        int ans=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                int gcded=gcd(nums[i],nums[j]);
                nums[i]=gcded;
                nums[j]=gcded;
            }
        }
        for(int i=0;i<nums.length;i++){
            ans+=nums[i];
        }
        return ans;
    }
    public int gcd(int a,int b){
        while (a/b!=0){
            int c=a%b;
            a=b;
            b=c;
        }
        return b;
    }
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list=new ArrayList<>();
        TreeNode predecessor=null;
        while (root!=null){
            if(root.left==null){
                list.add(root.val);
                root=root.right;
            }else {
                predecessor=root.left;
                while (predecessor.right!=null&&predecessor.right!=root){
                    predecessor=predecessor.right;
                }
                if(predecessor.right==null){
                    predecessor.right=root;
                    root=root.left;
                }else {
                    list.add(root.val);
                    predecessor.right=null;
                    root=root.right;
                }
            }
        }
        return list;
    }
    public void inorder(TreeNode root, List<Integer> list){
        if(root==null){
            return;
        }
        inorder(root.left,list);
        list.add(root.val);
        inorder(root.right,list);
    }
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        Queue<TreeNode> queue=new LinkedList<>();
        queue.offer(root);
        int ans=0;
        while (!queue.isEmpty()){
            int size=queue.size();
            while (size>0){
                TreeNode node = queue.poll();
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
                size--;
            }
            ans++;
        }
        return ans;
    }

    public TreeNode invertTree(TreeNode root) {
        if(root==null){
            return null;
        }
        TreeNode left=invertTree(root.left);
        TreeNode right=invertTree(root.right);
        root.left=right;
        root.right=left;
        return root;
    }
    // 对称二叉树
    public boolean isSymmetric(TreeNode root) {
//        return check(root.right,root.left);
        return check(root,root);
    }
    public boolean check(TreeNode p,TreeNode q){
        Queue<TreeNode> queue=new LinkedList<>();
        queue.offer(p);
        queue.offer(q);
        while (!queue.isEmpty()){
            TreeNode u = queue.poll();
            TreeNode v = queue.poll();
            if(u==null&&v==null){
                continue;
            }
            if(u==null||v==null||u.val!=v.val){
                return false;
            }
            queue.offer(u.left);
            queue.offer(v.right);
            queue.offer(u.right);
            queue.offer(v.left);
        }
        return true;
    }

    /**
     * 前K个高频元素
     * 给你一个整数数组 nums 和一个整数 k ，请你返回其中出现频率前 k 高的元素。你可以按 任意顺序 返回答案。
     * @param nums
     * @param k
     * @return
     */
    public int[] topKFrequent(int[] nums, int k) {
        Queue<Map.Entry<Integer,Integer>> queue=new PriorityQueue<>((o1, o2) -> o2.getValue()-o1.getValue());
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        queue.addAll(map.entrySet());
        int[] array=new int[k];
        for(int i=0;i<k;i++){
            array[i]=queue.poll().getKey();
        }
        return array;
    }
    public ListNode swapPairs(ListNode head) {
        ListNode dummy=new ListNode(0,head);
        ListNode temp=dummy;
        while(temp.next!=null&&temp.next.next!=null){
            ListNode temp1=temp.next;
            ListNode temp2=temp.next.next;
            temp.next=temp1.next;
            temp1.next=temp2.next;
            temp2.next=temp1;
            temp=temp1;
        }
        return dummy.next;
    }
    /*
    随机链表的复制
     */
    HashMap<Node,Node> nodeMap=new HashMap<>();
    public Node copyRandomList(Node head) {
        if(head==null){
            return head;
        }
        if(!nodeMap.containsKey(head)){
            Node node=new Node(head.val);
            nodeMap.put(head,node);
            node.next=copyRandomList(head.next);
            node.random=copyRandomList(head.random);
        }
        return nodeMap.get(head);
    }

    /**
     * 前序中序构建二叉树
     */
    HashMap<Integer,Integer> indexMap=new HashMap<>();
    public TreeNode mybuildTree(int[] preorder, int[] inorder,int preLeft,int preRight,int inLeft,int inRight){
        if(preLeft>preRight){
            return null;
        }
        int preRoot=preLeft;
        int inRoot=indexMap.get(preorder[preRoot]);
        int leftSize=inRoot-inLeft;
        TreeNode root=new TreeNode(preorder[preRoot]);
        root.left=mybuildTree(preorder,inorder,preLeft+1,preRoot+leftSize,inLeft,inRoot-1);
        root.right=mybuildTree(preorder,inorder,preLeft+leftSize+1,preRight,inRoot+1,inRight);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++){
            indexMap.put(inorder[i],i);
        }
        return mybuildTree(preorder,inorder,0,inorder.length-1,0,inorder.length-1);
    }
    /*
    二叉树路径和
    父节点到子节点路径和为target
     */
    private int ans;
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long,Integer> map=new HashMap<>();
        map.put(0L,1);
        dfs(root,targetSum,0,map);
        return ans;
    }
    private void dfs(TreeNode root,int targetSum,long s,Map<Long,Integer> map){
        if(root==null){
            return;
        }
        s+=root.val;
        ans+=map.getOrDefault(s-targetSum,0);
        map.merge(s,1,Integer::sum);
        dfs(root.left,targetSum,s,map);
        dfs(root.right,targetSum,s,map);
        map.merge(s,-1,Integer::sum);
    }
    /*
    二叉树 的最近公共祖先
    所有的node.val不同
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null||root==p||root==q){
            return root;
        }
        TreeNode left=lowestCommonAncestor(root.left,p,q);
        TreeNode right=lowestCommonAncestor(root.right,p,q);
        if(left!=null&&right!=null){
            return root;
        }
        if(left!=null){
            return left;
        }
        if(right!=null){
            return right;
        }
        return null;
    }
    // 二叉树的最大路径和
    private int ansMax=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return ansMax;
    }
    private int dfs(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=dfs(root.left);
        int right=dfs(root.right);
        int sum=root.val+left+right+root.val;
        ansMax=Math.max(ansMax,sum);
        return Math.max(Math.max(left,right)+root.val,0);
    }
    /*
    划分字母区间
     */
    public List<Integer> partitionLabels(String s) {
        int[] last=new int[26];
        for(int i=0;i<s.length();i++){
            last[s.charAt(i)-'a']=i;
        }
        List<Integer> ans=new ArrayList<>();
        int start=0,end=0;
        for(int i=0;i<s.length();i++){
            end=Math.max(end,last[s.charAt(i)-'a']);
            if(end==i){
                ans.add(end-start+1);
                start=end+1;
            }
        }
        return ans;
    }

    /**
     * N皇后问题
     * 八个方向不能有皇后 求n×n棋盘上的放n个皇后的所有方案
     * 每行都有一个皇后 考虑该列不能有
     * @param n
     * @return
     */
    public List<List<String>> solveNQueens(int n) {
        int[] queens = new int[n];
        Arrays.fill(queens,-1);
        List<List<String>> ans=new ArrayList<>();
        Set<Integer> columns=new HashSet<>();
        Set<Integer> diagonals1=new HashSet<>();
        Set<Integer> diagonals2=new HashSet<>();
        backtrack(0,n,ans,queens,columns,diagonals1,diagonals2);
        return ans;
    }
    private void backtrack(int row,int n,List<List<String>> ans,int[] queens,Set<Integer> columns,Set<Integer> diagonals1,Set<Integer> diagonals2){
        if(row==n){
            ans.add(generateQueens(queens,n));
        }else {
            for(int i=0;i<n;i++){
                if(columns.contains(i)){
                    continue;
                }
                int diagonal1=row-i;
                if(diagonals1.contains(diagonal1)){
                    continue;
                }
                int diagonal2=row+i;
                if(diagonals2.contains(diagonal2)){
                    continue;
                }
                queens[row]=i;
                columns.add(i);
                diagonals1.add(diagonal1);
                diagonals2.add(diagonal2);
                backtrack(row+1,n,ans,queens,columns,diagonals1,diagonals2);
                queens[row]=-1;
                columns.remove(i);
                diagonals1.remove(diagonal1);
                diagonals2.remove(diagonal2);
            }
        }
    }
    private List<String> generateQueens(int[] queens,int n) {
        List<String> board=new ArrayList<>();
        for(int i=0;i<n;i++){
            char[] chars=new char[n];
            Arrays.fill(chars,'.');
            chars[queens[i]]='Q';
            board.add(new String(chars));
        }
        return board;
    }

    /**
     * 不同路径
     * 从左上角到右下角 只能向下和向右 问有多少种路径
     * dp[i][j]=dp[i-1][j]+dp[i][j-1]
     * @param m
     * @param n
     * @return
     */
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m][n];
        dp[0][0]=0;
        Arrays.fill(dp[0],1);
        for(int i=1;i<m;i++){
            dp[i][0]=1;
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                dp[i][j]=dp[i-1][j]+dp[i][j-1];
            }
        }
        return dp[m-1][n-1];
    }

    /**
     * 最小路径和
     * min(dp[i-1][j],dp[i][j-1])+grid[i][j]
     * @param grid
     * @return
     */
    public int minPathSum(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][] dp=new int[m][n];
        dp[0][0]=grid[0][0];
        for(int i=1;i<m;i++){
            dp[i][0]=dp[i-1][0]+grid[i][0];
        }
        for(int j=1;j<n;j++){
            dp[0][j]=dp[0][j-1]+grid[0][j];
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
//                int up=i-1>=0?dp[i-1][j]:Integer.MAX_VALUE;
//                int left=j-1>=0?dp[i][j-1]:Integer.MAX_VALUE;
                dp[i][j]=Math.min(dp[i-1][j],dp[i][j-1])+grid[i][j];
            }
        }
        return dp[m-1][n-1];
    }
    // 编辑距离 word1 转换到word2的最小距离 操作为 增加删除 替换
    // 问题可以简单化为 一、增加word1 二、增加word2 三、替换word1
    // dp 状态为a到b的最短距离 三种操作的距离的最小值
    // 三种不同的情况
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        if(m==0 || n==0){
            return m+n;
        }
        int[][] dp=new int[m+1][n+1];
        for(int i=0;i<=m;i++){
            dp[i][0]=i;
        }
        for(int j=0;j<=n;j++){
            dp[0][j]=j;
        }
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                int left=dp[i][j-1]+1;
                int up=dp[i-1][j]+1;
                int left_up=dp[i-1][j-1];
                if(word1.charAt(i-1)!=word2.charAt(j-1)){
                    left_up+=1;
                }
                dp[i][j] = Math.min(left, Math.min(up, left_up));
            }
        }
        return dp[m][n];
    }
    public int horseRace(int[] tj, int[] qw) {
        Arrays.sort(tj);
        Arrays.sort(qw);

        int n = tj.length;
        int tSlow = 0, tFast = n - 1;
        int qSlow = 0, qFast = n - 1;
        int win = 0;

        while (tSlow <= tFast) {
            if (tj[tFast] > qw[qFast]) {
                win++;
                tFast--;
                qFast--;
            } else if (tj[tFast] < qw[qFast]) {
                if (tj[tSlow] < qw[qFast]) {
                    win--;
                }
                tSlow++;
                qFast--;
            } else {
                if (tj[tSlow] > qw[qSlow]) {
                    win++;
                    tSlow++;
                    qSlow++;
                } else {
                    if (tj[tSlow] < qw[qFast]) {
                        win--;
                    }
                    tSlow++;
                    qFast--;
                }
            }
        }

        return win * 200;
    }
}
