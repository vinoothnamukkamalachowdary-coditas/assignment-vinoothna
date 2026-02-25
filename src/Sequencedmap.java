import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.SequencedCollection;
import java.util.SequencedMap;

public class Sequencedmap {
    public static void main(String[] args) {
        SequencedMap<Integer,String> hm = new LinkedHashMap<>();
        hm.put(1,"first name");
        hm.put(2,"middlename");
        hm.put(3,"lastname");
        hm.putFirst(0,"Name");
        hm.putLast(4,"full name");
        System.out.println("Forward order of map is:");
        hm.forEach((k,v) -> System.out.println(k + " " + v));
        System.out.println("The reverse order of map is:");
        hm.reversed().forEach((k,v) -> System.out.println(k + " " + v));
    }
}