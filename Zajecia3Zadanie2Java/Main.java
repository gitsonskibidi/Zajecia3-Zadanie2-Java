public class Main {
    public static void main(String[] args) {
        DataBuffer buffer = new DataBuffer();

        Thread producent = new Thread(new Producent(buffer));
        Thread konsument = new Thread(new Konsument(buffer));

        producent.start();
        konsument.start();

        try {
            producent.join();
            konsument.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Program zakończony");
    }
}
