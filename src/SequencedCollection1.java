import java.util.ArrayList;
import java.util.SequencedCollection;

public class SequencedCollection1{
    public static void main(String[] args) {
        SequencedCollection<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(3);
        list.add(4);
        list.addFirst(1);
        list.addLast(5);
        list.getFirst();
        list.getLast();
        //For-Each is a consumer type built in functional Interface
//        list.forEach(integer -> {
//            System.out.println("The forward order of list is:" + list);
//        });
        for(int num : list){
            System.out.println("The original list after adding the elements:" + num);
        }
        System.out.println("The reverse order of list is:" + list.reversed());
        //Removing the elements of sequenced collections
        list.removeFirst();
        list.removeLast();
        System.out.println("After the changes made by removing the first and last element of list:" + list);
    }
}