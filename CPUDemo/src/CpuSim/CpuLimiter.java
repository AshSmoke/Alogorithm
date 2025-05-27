package CpuSim;

import java.util.concurrent.locks.LockSupport;

import java.util.concurrent.locks.LockSupport;

public class CpuLimiter {
    // 微调后的 LOAD，建议从 0.45 开始
    private static final double LOAD = 0.5;
    // 较短周期（100ms）提高控制精度
    private static final long CYCLE_MS = 100;

    public static void main(String[] args) {
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("核心数: " + cores);

        for (int i = 0; i < cores; i++) {
            Thread t = new Thread(new LoadTask(), "CPU-Limiter-" + i);
            t.start();
        }
    }

    static class LoadTask implements Runnable {
        @Override
        public void run() {
            long busyNs = (long)(CYCLE_MS * LOAD * 1_000_000L);
            long idleNs = (CYCLE_MS * 1_000_000L) - busyNs;

            while (true) {
                long start = System.nanoTime();
                // 忙等阶段
                while ((System.nanoTime() - start) < busyNs) {
                    // 空转占用 CPU
                }
                // 精准休眠
                LockSupport.parkNanos(idleNs);
            }
        }
    }
}


