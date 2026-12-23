import java.util.concurrent.*;

public class CourierCalls {

    static void callCourier() {
        try {
            Thread.sleep(200);   // pretend this is a slow API
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static long time(ExecutorService pool) {
        var start = System.currentTimeMillis();
        try (pool) {
            for (int i = 0; i < 1000; i++) {
                pool.submit(CourierCalls::callCourier);
            }
        }
        return System.currentTimeMillis() - start;
    }

    public static void main(String[] args) {
        System.out.println("50 normal threads: "
                + time(Executors.newFixedThreadPool(50)) + " ms");
        System.out.println("virtual threads:   "
                + time(Executors.newVirtualThreadPerTaskExecutor()) + " ms");
    }
}
