package Hot200;

import java.util.*;

public class new7 {
    public static void main(String[] args) {
        System.out.println(calculate("1#2#3#4*5"));
    }
    public static int[] RightSideView (int[] nums) {
        // write code here
        List<Integer> ans=new LinkedList<>();
        if(nums.length==0||nums==null){
            return new int[0];
        }
        dfs(nums,0,0,ans);
        int[] res=new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            res[i]=ans.get(i);
        }
        return res;
    }

    public static void dfs(int[] nums,int index,int deepth,List<Integer> ans){
        if(index<0||index>=nums.length||nums[index]==-1){
            return;
        }
        if(ans.size()==deepth){
            ans.add(nums[index]);
        }
        int right=index*2+2;
        int left=index*2+1;
        dfs(nums,right,deepth+1,ans);
        dfs(nums,left,deepth+1,ans);
    }
    public static int calculate(String expr){
        Deque<Integer> values=new LinkedList<>();
        int nxtfirst=0;
        while (true){
            nxtfirst++;
            if(nxtfirst==expr.length()||expr.charAt(nxtfirst)=='#'||expr.charAt(nxtfirst)=='x'){
                break;
            }
        }
        Integer valueOfFirst = Integer.valueOf(expr.substring(0, nxtfirst));
        values.push(valueOfFirst);
        int i=nxtfirst;
        while (i<expr.length()){
            if(expr.charAt(i)=='#'){
                int nxt=i+1;
                while (true){
                    nxt++;
                    if(nxt==expr.length()||expr.charAt(nxt)=='#'||expr.charAt(nxt)=='x'){
                        break;
                    }
                }
                Integer valueOf = Integer.valueOf(expr.substring(i, nxt));
                values.push(values.pop()+valueOf);
                i=nxt;
            }
            if(expr.charAt(i)=='x'){
                int nxt=i+1;
                while (true){
                    nxt++;
                    if(nxt==expr.length()||expr.charAt(nxt)=='#'||expr.charAt(nxt)=='x'){
                        break;
                    }
                }
                Integer valueOf = Integer.valueOf(expr.substring(i, nxt));
                values.push(valueOf);
            }
        }
        int ans=1;
        while (!values.isEmpty()){
            ans*=values.pop();
        }
        return ans;
    }
    // 优先队列 统计最大值 多个第二最小值的话 取靠左的
//    public static int[] findStrongestSquad (int[] powers) {
//        PriorityQueue<Map.Entry<Integer,Integer>>queue=new PriorityQueue<>(((o1, o2) -> o1.getKey()- o2.getKey()));
//        // write code here
//        HashMap<Integer,Integer> map=new HashMap<>();
//        for(int i=0;i<powers.length;i++){
//            map.put(powers[i],i);
//        }
//
//    }
}
