package XinYe;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        List<int[]> tasks = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            int F = scanner.nextInt();
            int B = scanner.nextInt();
            int L = scanner.nextInt();
            int T = scanner.nextInt();
            tasks.add(new int[]{F, B, L, T});
        }
        List<int[]> jobList = new ArrayList<>();
        for (int[] task : tasks) {
            int F = task[0], B = task[1], L = task[2], T_val = task[3];
            int A = Math.max(F, B) + L;
            jobList.add(new int[]{A, T_val});
        }
        List<int[]> list1 = new ArrayList<>();
        List<int[]> list2 = new ArrayList<>();
        for (int[] job : jobList) {
            int A = job[0];
            int T_val = job[1];
            if (A <= T_val) {
                list1.add(job);
            } else {
                list2.add(job);
            }
        }
        Collections.sort(list1, (a, b) -> a[0] - b[0]);
        Collections.sort(list2, (a, b) -> b[1] - a[1]);
        List<int[]> sequence = new ArrayList<>();
        sequence.addAll(list1);
        sequence.addAll(list2);
        long lastDevEnd = 0;
        long lastTestEnd = 0;
        for (int[] job : sequence) {
            int A = job[0];
            int T_val = job[1];
            long devStart = lastDevEnd;
            long devEnd = devStart + A;
            lastDevEnd = devEnd;
            long testStart = Math.max(lastTestEnd, devEnd);
            long testEnd = testStart + T_val;
            lastTestEnd = testEnd;
        }
        System.out.println(lastTestEnd);
    }
    public ArrayList<ArrayList<Integer>> getAncestors(int m, int[][] dependencyChain) {
        // 构建邻接表
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            graph.add(new ArrayList<>());
        }
        // 构建入度数组
        int[] inDegree = new int[m];
        // 构建图
        for (int[] edge : dependencyChain) {
            int from = edge[0];
            int to = edge[1];
            graph.get(from).add(to);
            inDegree[to]++;
        }
        // 使用队列进行拓扑排序
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        // 存储每个节点的所有祖先节点
        List<Set<Integer>> ancestors = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            ancestors.add(new HashSet<>());
        }
        // 拓扑排序过程中更新祖先节点信息
        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int neighbor : graph.get(current)) {
                // 将当前节点的祖先传递给邻居节点
                ancestors.get(neighbor).addAll(ancestors.get(current));
                // 当前节点本身也是邻居节点的祖先
                ancestors.get(neighbor).add(current);
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        // 转换为要求的输出格式
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            ArrayList<Integer> sortedAncestors = new ArrayList<>(ancestors.get(i));
            Collections.sort(sortedAncestors);
            result.add(sortedAncestors);
        }
        return result;
    }
}
