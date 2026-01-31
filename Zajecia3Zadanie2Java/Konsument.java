public class Konsument implements Runnable {
    private DataBuffer buffer;

    public Konsument(DataBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            try {
                System.out.println("Konsument czeka na wiadomość...");
                String msg = buffer.konsument();
                System.out.println("Konsument otrzymał: " + msg);
                Thread.sleep(150);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
