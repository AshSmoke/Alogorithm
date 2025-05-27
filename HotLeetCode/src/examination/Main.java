package examination;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        int[] nums=new int[t];
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<t;i++){
            nums[i]=in.nextInt();
            for (int j=1;j<=nums[i];j++){
                list.add(j);
            }
        }
        int[] array=new int[list.size()];
        int k=0;
        for (Integer i : list) {
            array[k++]=i;
        }
        System.out.println(countSon(array));
    }

    public static int countSon(int[] nums){
        int len=nums.length;
        Set<String> ans=new HashSet<>();
        for(int i=0;i<len;i++){
            HashSet<Integer> set=new HashSet<>();
            int max=nums[i];
            int min=nums[i];
            for(int j=i;j<len;j++){
                if (set.contains(nums[j])){
                    break;
                }
                set.add(nums[j]);
                max=Math.max(max,nums[j]);
                min=Math.min(min,nums[j]);
                if(max-min==j-i){
                    int[] ints = Arrays.copyOfRange(nums, i, j+1);
                    String s = Arrays.toString(ints);
//                    System.out.println(s);
                    ans.add(s);
                }
            }
        }
        for (String an : ans) {
            System.out.println(an);
        }
        return ans.size();
    }
}
