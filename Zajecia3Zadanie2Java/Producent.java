public class Producent implements Runnable {
    private DataBuffer buffer;

    public Producent(DataBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        String[] messages = {
            "Wiadomość 1",
            "Wiadomość 2",
            "Wiadomość 3",
            "Wiadomość 4",
            "Wiadomość 5"
        };

        for (String msg : messages) {
            try {
                System.out.println("Producent wysyła: " + msg);
                buffer.producent(msg);
                System.out.println("Producent wysłał: " + msg);
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
