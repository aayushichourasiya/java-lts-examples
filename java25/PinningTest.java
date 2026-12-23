import java.util.concurrent.*;

public class PinningTest {

    static void callCourier() {
        var lock = new Object();
        synchronized (lock) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        var start = System.currentTimeMillis();
        try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100; i++) {
                pool.submit(PinningTest::callCourier);
            }
        }
        System.out.println(System.currentTimeMillis() - start + " ms");
    }
}
