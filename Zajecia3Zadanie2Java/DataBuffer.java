public class DataBuffer {
    private String t;
    private boolean r = false;

    public synchronized void producent(String i) throws InterruptedException {
        while (r) {
            wait();
        }
        t = i;
        r = true;
        notify();
    }

    public synchronized String konsument() throws InterruptedException {
        while (!r) {
            wait();
        }
        r = false;
        notify();
        return t;
    }
}
