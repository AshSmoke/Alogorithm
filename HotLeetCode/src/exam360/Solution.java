package exam360;

import java.security.PrivateKey;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Solution {

    public int calculatingScore (String text) {
        // write code here
        String[] words = text.split(" ");
        int count=0;
        // 变成小写
        for (String word : words) {
            String lowerCase = word.toLowerCase();
            if(lowerCase.equals("coder")){
                count++;
            }
        }
        return count;
    }

    private static final int[] PRIMES = {
            2,3,5,7,11,13,17,19,23,29,31,37,41,43,47,53,59,61,67,71,73,79,83,89,97
    };


    private static  int getNon(int n){
        if(n==1){
            return 1;
        }
        for(int p:PRIMES){
            if(n%p==0){
                int k =0;
                long temp=n;
                while(temp>1 &&temp%p==0){
                    k++;
                    temp /=p;

                }
                if(temp ==1){
                    return (k%2==0) ? 1 :p;
                }
            }
        }
        return 1;
    }

    public long squareNumbers (int[] a) {
        // write code here
        Map<Integer, Integer> counts = new HashMap<>();
        for(int num : a){
            int part = getNon(num);
            counts.put(part, counts.getOrDefault(part, 0) + 1);
        }
        long totalPairs = 0;
        for(int count : counts.values()){
            totalPairs += (long)count*(count-1)/2;
        }
        return totalPairs;
    }

    public long NN_Box (int[] a) {
        int n = a.length;
        if (n==0){
            return 0;
        }
        int k = n/2;
        if(k==0){
            return 0;
        }
        long[][] prev = new long[k+1][2];
        long[][] curr = new long[k+1][2];
        long IMPOSSIBLE = Long.MIN_VALUE/2;
        for(int j=0;j<=k;j++){
            prev[j][0] = IMPOSSIBLE;
            prev[j][1] = IMPOSSIBLE;
        }
        prev[0][0] = 0;
        prev[1][1] = a[0];
        for(int i=1;i<n;i++){
            for(int j=0;j<=k;j++){
                curr[j][0] = IMPOSSIBLE;
                curr[j][1] = IMPOSSIBLE;
            }
            for(int j=0;j<=k;j++){
                curr[j][0] = Math.max(prev[j][0],prev[j][1]);

                if(j>0 && prev[j-1][0] != IMPOSSIBLE){
                    curr[j][1] = prev[j-1][0]+a[i];
                }
            }
            long[][] temp = prev;
            prev = curr;
            curr = temp;

        }
        return Math.max(prev[k][0],prev[k][1]);
    }
}
