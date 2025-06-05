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
}
