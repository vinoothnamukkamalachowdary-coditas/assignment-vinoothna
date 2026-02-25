import java.util.LinkedHashSet;
import java.util.SequencedCollection;

public class Sequencedset{
    public static void main(String[] args) {

        SequencedCollection<String> set = new LinkedHashSet<>();

        // SequencedSet methods (available from Java 21)
        set.addFirst("Apple");
        set.add("Banana");
        set.add("Mango");
        set.addLast("Orange");
        System.out.println("First element: " + set.getFirst());
        System.out.println("Last element: " + set.getLast());
        System.out.println("Original set:" + set);
        System.out.println("Reversed view: " + set.reversed());
    }
}
