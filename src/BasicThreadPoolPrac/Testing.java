package BasicThreadPoolPrac;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Testing {

    static void main() {
        var t1 = new Thread(() -> System.out.println("HIIIII"));
        var t2 = Thread.startVirtualThread(() -> System.out.println("Hi I am starting a  vt"));

        try (ExecutorService vtexec = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i <= 100_000; i++) {
                vtexec.execute(() -> System.out.println("HI I AM VT"));
            }
        }

    }
}
