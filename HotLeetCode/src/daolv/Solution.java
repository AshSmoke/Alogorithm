package daolv;

import java.util.Arrays;
import java.util.Scanner;
import java.util.TreeMap;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[][] cities = new int[n][2];
        for (int i = 0; i < n; i++) {
            cities[i][0] = sc.nextInt();
            cities[i][1] = sc.nextInt();
        }
        Arrays.sort(cities, (a, b)->Integer.compare(a[0],b[0]));
        TreeMap<Integer, Long> dp = new TreeMap<>();
        dp.put(Integer.MIN_VALUE, 0L);
        long maxHappiness = 0;
        for(int[] city : cities){
            int x = city[0];
            int y = city[1];
            long preMax = dp.floorEntry(x-k).getValue();
            long currentHappines = preMax +y;
            maxHappiness = Math.max(maxHappiness, currentHappines);
            dp.put(x,maxHappiness);
        }
        System.out.println(maxHappiness);
    }
}
