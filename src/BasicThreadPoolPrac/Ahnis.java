void main() {
    var countDownLatch = new CountDownLatch(3);

    try (var executor = Executors.newFixedThreadPool(2)) {
        for (int i = 0; i <= 10; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Inside task " + taskId);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                countDownLatch.countDown();
            });
        }
    }
}