package MultithreadingPrac;

import java.util.concurrent.CompletableFuture;

public class CompletableFuturePrac {
    static void main() {
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(()->{
            try {
                Thread.sleep(1000);
                return 1;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        CompletableFuture<Integer>f2 = CompletableFuture.supplyAsync(()->{
            try {
                Thread.sleep(2000);
                return 2;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });


        CompletableFuture<Void> res = f1.thenCombine(f2,(a, b)->a+b)
                .thenAccept(System.out::println);

        res.join();

    }
}
