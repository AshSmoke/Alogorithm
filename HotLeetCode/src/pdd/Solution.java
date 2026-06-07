package pdd;
import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while (T-- > 0) {
            int n = scanner.nextInt();
            int A = scanner.nextInt();
            int B = scanner.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            int INF = n + 10;
            int[] dp = new int[n + 1];
            Arrays.fill(dp, INF);
            dp[0] = 0;
            Deque<Integer> q_max = new ArrayDeque<>();
            Deque<Integer> q_min = new ArrayDeque<>();
            Deque<Integer> q_dp = new ArrayDeque<>();
            int l = 0;
            for (int i = 0; i < n; i++) {
                while (!q_max.isEmpty() && a[q_max.peekLast()] <= a[i]) {
                    q_max.pollLast();
                }
                q_max.addLast(i);
                while (!q_min.isEmpty() && a[q_min.peekLast()] >= a[i]) {
                    q_min.pollLast();
                }
                q_min.addLast(i);
                while (l <= i) {
                    if (q_max.isEmpty() || q_min.isEmpty()) {
                        break;
                    }
                    int maxVal = a[q_max.peekFirst()];
                    int minVal = a[q_min.peekFirst()];
                    if (maxVal - minVal > A) {
                        l++;
                        while (!q_max.isEmpty() && q_max.peekFirst() < l) {
                            q_max.pollFirst();
                        }
                        while (!q_min.isEmpty() && q_min.peekFirst() < l) {
                            q_min.pollFirst();
                        }
                    } else {
                        break;
                    }
                }
                if (i >= B - 1) {
                    int j0 = i - B + 1;
                    while (!q_dp.isEmpty() && dp[q_dp.peekLast()] >= dp[j0]) {
                        q_dp.pollLast();
                    }
                    q_dp.addLast(j0);
                    while (!q_dp.isEmpty() && q_dp.peekFirst() < l) {
                        q_dp.pollFirst();
                    }
                    if (!q_dp.isEmpty()) {
                        dp[i + 1] = dp[q_dp.peekFirst()] + 1;
                    }
                }
            }
            if (dp[n] >= INF) {
                System.out.println(-1);
            } else {
                System.out.println(dp[n]);
            }
        }
        scanner.close();
    }
}