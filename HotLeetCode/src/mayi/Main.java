package mayi;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Main {
    static class BIT {
        int n;
        int[] tree;
        BIT(int n) {
            this.n = n;
            tree = new int[n + 2];
        }
        void add(int idx, int val) {
            while (idx <= n) {
                tree[idx] += val;
                idx += idx & -idx;
            }
        }
        int sum(int idx) {
            int res = 0;
            while (idx > 0) {
                res += tree[idx];
                idx -= idx & -idx;
            }
            return res;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }
            int[] leftInv = new int[n + 1];
            BIT ftLeft = new BIT(n);
            for (int i = 0; i < n; i++) {
                int num = a[i];
                int larger = i - ftLeft.sum(num); // 已插入i个元素中，比num大的数量
                leftInv[i + 1] = leftInv[i] + larger;
                ftLeft.add(num, 1);
            }
            int[] suffixInv = new int[n + 1];
            BIT ftRight = new BIT(n);
            for (int i = n - 1; i >= 0; i--) {
                int num = a[i];
                int smaller = ftRight.sum(num - 1); // 已插入元素中，比num小的数量
                suffixInv[i] = suffixInv[i + 1] + smaller;
                ftRight.add(num, 1);
            }
            int total = leftInv[n]; // 原数组总逆序对数目
            int minSum = total;
            // 遍历所有可能的i（前i个元素，1<=i<=n-1）
            for (int i = 1; i <= n - 1; i++) {
                int current = leftInv[i] + suffixInv[i];
                if (current < minSum) {
                    minSum = current;
                }
            }
            System.out.println(Math.min(total, minSum));
        }
    }
}
