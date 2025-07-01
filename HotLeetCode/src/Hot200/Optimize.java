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
}
