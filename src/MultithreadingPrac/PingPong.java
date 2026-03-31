package MultithreadingPrac;

public class PingPong {
    private boolean isPingTurn = true;

    public synchronized void playPing(){
        while (!isPingTurn){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Ping Turn");
        isPingTurn = false;
        notify();
    }

    public synchronized void playPong(){
        while (isPingTurn){
            try{
                wait();
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }
        System.out.println("Pong turn");
        isPingTurn = true;
        notify();
    }

     void main() {

        // Thread 1: Always tries to Ping
        new Thread(() -> {
            for (int i = 0; i < 5; i++) this.playPing();
        }).start();

        // Thread 2: Always tries to Pong
        new Thread(() -> {
            for (int i = 0; i < 5; i++) this.playPong();
        }).start();
    }
}
