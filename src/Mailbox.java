import java.util.List;

public class Mailbox {
    private List<String> letters;

    public Mailbox() {
    }

    public synchronized void addLetter(String letter){
        letters.add(letter);
        System.out.println("Dopis doručen: " + letter);
    }

    public synchronized void getLetter(String letter){
        if (letters.contains(letter)){
            letters.remove(letter);
            System.out.println("Dopis vyzvednut: " + letter);
        }
        else {
            System.out.println("Womp womp");
        }
    }
}
