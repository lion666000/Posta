public class Main {
    public static void main(String[] args) {
        Mailbox m = new Mailbox();

        Thread postak = new Thread(()->{
            m.addLetter("Hawk");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread adresat = new Thread(()->{
            m.getLetter("Hawk");
        });

        postak.start();

        try {
            postak.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        adresat.start();
    }
}