package Hot200;

import java.util.HashMap;
import java.util.Map;

public class Optimize {
    /**
     * 无重复最长子串 不使用hashmap实现
     * @param s
     * @return
     */
    public int lengthOfLongestSubstring(String s){
        /*
        hashmap做法
         */
//        Map<Character,Integer> map=new HashMap<>();
//        int max=0;
//        for(int i=0,j=0;i<s.length();i++){
//            if(map.containsKey(s.charAt(j))){
//                int index=map.get(s.charAt(j));
//                while (i<=index){
//                    map.remove(s.charAt(i));
//                    i++;
//                }
//                map.put(s.charAt(j),j);
//            }else {
//                map.put(s.charAt(j),j);
//                max=Math.max(max,j-i+1);
//            }
//        }
//        return max;
        /*
        ASCII 标记
         */
        int len=s.length();
        if(len==0){
            return 0;
        }
        boolean[] visited=new boolean[256];
        int maxLen=0;
        int left=0;
        for(int right=0;right<len;right++){
            char currentChar=s.charAt(right);
            while (visited[currentChar]){
                visited[s.charAt(left)]=false;
                left++;
            }
            visited[currentChar]=true;
            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
        /*
        char-'a'标记
        只能满足纯字母字符串
         */
//        int len=s.length();
//        if(len==0){
//            return 0;
//        }
//        boolean[] visited=new boolean[26];
//        int maxLen=0;
//        int left=0;
//        for(int right=0;right<len;right++){
//            char currentChar = s.charAt(right);
//            while (visited[currentChar-'a']){
//                visited[s.charAt(left)-'a']=false;
//                left++;
//            }
//            visited[currentChar-'a']=true;
//            maxLen=Math.max(maxLen,right-left+1);
//        }
//        return maxLen;
    }

    /**
     * 反转链表
     * @param head
     * @return
     */
    public ListNode reverseList(ListNode head){
        ListNode prev=null;
        ListNode cur=head;
        while(cur!=null){
            ListNode next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;
        }
        return prev;
    }

    /**
     * 数组中的第k大元素
     * @param nums
     * @param k
     * @return
     */
    public int findKthLargest(int[] nums, int k){
        heapSort(nums);
        return nums[nums.length-k];
    }
    private void heapSort(int[] nums){
        int len=nums.length;
        for(int i=len/2;i>=0;i--){
            bigHeapGen(nums,len,i);
        }
        for(int i=len-1;i>=0;i--){
            int temp=nums[i];
            nums[i]=nums[0];
            nums[0]=temp;
            bigHeapGen(nums,i,0);
        }
    }
    private void bigHeapGen(int[] arr,int len,int father){
        int largest=father;
        int left=2*father+1;
        int right=2*father+2;
        if(left<len&&arr[left]>arr[largest]){
            largest=left;
        }
        if(right<len&&arr[right]>arr[largest]){
            largest=right;
        }
        if(largest!=father){
            int temp=arr[largest];
            arr[largest]=arr[father];
            arr[father]=temp;
            bigHeapGen(arr,len,largest);
        }
    }
    /**
     * 使用优先队列实现
     */
    public int maximalSquare(char[][] matrix) {
        int[][] dp=new int[matrix.length][matrix[0].length];

        return 0;
    }
    /*
    k个一组翻转链表
     */
    public ListNode reverseKGroup(ListNode head, int k) {
        int len=0;
        for(ListNode cur=head;cur!=null;cur=cur.next){
            len++;
        }
        ListNode dummy=new ListNode(0,head);
        ListNode p=dummy;
        ListNode prev=null;
        ListNode cur=head;
        for(;len>=k;len-=k){
            for(int i=0;i<k;i++){
                ListNode nextNode=cur.next;
                cur.next=prev;
                prev=cur;
                cur=nextNode;
            }
            ListNode nextP=p.next;
            p.next.next=cur;
            p.next=prev;
            p=nextP;
        }
        return dummy.next;
    }
    private String genarateStr(String s){
        StringBuilder sb=new StringBuilder();
        sb.append("#");
        for (char c : s.toCharArray()) {
            sb.append(c).append("#");
        }
        return sb.toString();
    }
    private String manacher(String s){
        String str=genarateStr(s);
        int ans=0;
        int[] r=new int[str.length()];
        int cur=0;
        int maxIndex=0;
        for(int i=1;i<str.length()-1;i++){
            // 如果 满足 则i关于cur有一个对称点 i点的半径可以简化计算
            if(cur+r[cur]>i){
                // 以i为中心的回文串半径
                // cur-(i-cur)
                r[i]=Math.min(r[2*cur-i],cur+r[cur]-i);
            }
            // 暴力扩展
            while (i-r[i]>=0&&i+r[i]<str.length()&&str.charAt(i-r[i])==str.charAt(i+r[i])){
                r[i]++;
            }
            r[i]--;
            // 超出区间边界更新区间中心
            if(i+r[i]>cur+r[cur]){
                cur=i;
            }
            // 维护最大区间 半径 中心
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
    public String longestPalindrome(String s) {
        return manacher(s);
    }

    /**
     * 最长公共子序列
     * 二维dp数组记录长度 三个方向来 如果当前位置相等则为左上角+1 不相等则为左边上边的最大值
     * 如果需要输出最长子序列 则需要记录路径 二维path
     * @param text1
     * @param text2
     * @return
     */
    public int longestCommonSubsequence(String text1, String text2) {
        int m=text1.length(),n=text2.length();
        int[][] dp=new int[m+1][n+1];
        int[][] path=new int[m+1][n+1];
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(text1.charAt(i-1)==text2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1]+1;
                    path[i][j]=1;
                }else if(dp[i-1][j]>dp[i][j-1]){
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
                sb.insert(0, text1.charAt(i));
                i--;
                j--;
            }else if(path[i][j]==2){
                i--;
            }else {
                j--;
            }
        }
        return sb.length();
    }
}
