package Classic150;

import java.util.*;
import java.util.stream.Collectors;

public class Opt {
    /**
     * 最后一轮hot100
     */
    /**
     * 两数之和
     * @param nums
     * @param target
     * @return
     */
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if(map.containsKey(target-nums[i])){
               return new int[]{i,map.get(target-nums[i])};
            }
            map.put(nums[i],i);
        }
        return new int[0];
    }

    /**
     * 字母异位词分组
     * @param strs
     * @return
     */
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        if(strs==null||strs.length==0){
            return ans;
        }
        Map<String,List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            List<String> list = map.getOrDefault(key,new ArrayList<>());
            list.add(str);
            map.put(key,list);
        }
        ans=map.values().stream().collect(Collectors.toList());
        return ans;
    }

    /**
     * 最长连续序列 on时间复杂度
     * 未排序整数序列
     * @param nums
     * @return
     */
//    public int longestConsecutive(int[] nums) {
//
//    }















}
