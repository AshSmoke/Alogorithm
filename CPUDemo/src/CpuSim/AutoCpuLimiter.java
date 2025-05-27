package CpuSim;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.locks.LockSupport;

public class AutoCpuLimiter {

    // 初始目标负载
    private static final double TARGET_LOAD = 0.5;
    // 每个周期（ms）
    private static final long CYCLE_MS = 100;
    private static final long CYCLE_NS = CYCLE_MS * 1_000_000L;

    // 每隔多少周期更新一次负载
    private static final int ADJUST_INTERVAL = 20;
    // 每次调整步长
    private static final double LOAD_STEP = 0.02;

    public static void main(String[] args) {
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("核心数: " + cores);

        for (int i = 0; i < cores; i++) {
            Thread t = new Thread(new LoadTask(), "Auto-CPU-Limiter-" + i);
            t.start();
        }
    }

    static class LoadTask implements Runnable {
        private final ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        private double currentLoad = TARGET_LOAD;

        @Override
        public void run() {
            long threadId = Thread.currentThread().getId();
            long lastCpuTime = threadMXBean.getThreadCpuTime(threadId);
            long lastWallTime = System.nanoTime();
            int cycleCount = 0;

            while (true) {
                long busyNs = (long) (CYCLE_NS * currentLoad);
                long idleNs = CYCLE_NS - busyNs;

                // 忙等阶段
                long start = System.nanoTime();
                while ((System.nanoTime() - start) < busyNs) {
                    // 空转
                }

                // 休眠阶段
                LockSupport.parkNanos(idleNs);

                cycleCount++;

                // 每隔 N 次周期进行一次 CPU 使用率测量并调整
                if (cycleCount >= ADJUST_INTERVAL) {
                    long nowCpuTime = threadMXBean.getThreadCpuTime(threadId);
                    long nowWallTime = System.nanoTime();

                    long deltaCpu = nowCpuTime - lastCpuTime;
                    long deltaWall = nowWallTime - lastWallTime;

                    double actualLoad = deltaCpu / (double) deltaWall;

                    // 简单反馈控制
                    if (actualLoad > TARGET_LOAD + 0.02) {
                        currentLoad = Math.max(0.01, currentLoad - LOAD_STEP);
                    } else if (actualLoad < TARGET_LOAD - 0.02) {
                        currentLoad = Math.min(0.99, currentLoad + LOAD_STEP);
                    }

                    // 打印当前状态
                    System.out.printf("[%s] 实际CPU: %.2f%%, 当前LOAD=%.2f\n",
                            Thread.currentThread().getName(), actualLoad * 100, currentLoad);

                    lastCpuTime = nowCpuTime;
                    lastWallTime = nowWallTime;
                    cycleCount = 0;
                }
            }
        }
    }
}
