package RedBook;

import java.util.Arrays;
import java.util.Comparator;
import java.util.*;

public class Main {
    private static final int LIMIT_L = 20;
    private static final int LIMIT_R = 20;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        String s = scanner.next();
        String best = s;

        int[] minIndexOrig = getMinIndexArray(s);

        for (int j = 1; j <= LIMIT_R && j <= n; j++) {
            if (j - 1 < n && minIndexOrig[j] < n) {
                int k = minIndexOrig[j] - j + 1;
                String s2 = applyRightSwap(s, j, k);
                if (s2.compareTo(best) < 0) {
                    best = s2;
                }
            }
        }

        for (int i = 2; i <= Math.min(n, LIMIT_L + 2); i++) {
            for (int k = 1; k <= i - 1; k++) {
                if (i - k - 1 >= 0 && i - 1 < n) {
                    String s1 = applyLeftSwap(s, i, k);
                    if (s1.compareTo(best) < 0) {
                        best = s1;
                    }
                    int[] minIndexS1 = getMinIndexArray(s1);
                    for (int j = 1; j <= LIMIT_R && j <= n; j++) {
                        if (j - 1 < n && minIndexS1[j] < n) {
                            int k2 = minIndexS1[j] - j + 1;
                            String s2 = applyRightSwap(s1, j, k2);
                            if (s2.compareTo(best) < 0) {
                                best = s2;
                            }
                        }
                    }
                }
            }
        }

        System.out.println(best);
    }

    private static int[] getMinIndexArray(String s) {
        int n = s.length();
        int[] minIndex = new int[n];
        minIndex[n - 1] = n - 1;
        for (int i = n - 2; i >= 0; i--) {
            if (s.charAt(i) <= s.charAt(minIndex[i + 1])) {
                minIndex[i] = i;
            } else {
                minIndex[i] = minIndex[i + 1];
            }
        }
        return minIndex;
    }

    private static String applyLeftSwap(String s, int i, int k) {
        StringBuilder sb = new StringBuilder(s);
        int idx1 = i - k - 1;
        int idx2 = i - 1;
        char temp = sb.charAt(idx1);
        sb.setCharAt(idx1, sb.charAt(idx2));
        sb.setCharAt(idx2, temp);
        return sb.toString();
    }

    private static String applyRightSwap(String s, int j, int k) {
        StringBuilder sb = new StringBuilder(s);
        int idx1 = j - 1;
        int idx2 = j + k - 1;
        char temp = sb.charAt(idx1);
        sb.setCharAt(idx1, sb.charAt(idx2));
        sb.setCharAt(idx2, temp);
        return sb.toString();
    }
}
