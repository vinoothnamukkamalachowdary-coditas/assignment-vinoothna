//9.Write a program to store employee ID and name using:-
//        HashMap - LinkedHashMap - TreeMap
//        Insert at least 5 entries in each map and print them.
//        Observe and explain the ordering behavior of each map.

import java.util.*;

public class MapDemo {
    public static void main(String[] args) {

        Map<Integer,String> hm = new HashMap<>();
        Map<Integer,String> lhm = new LinkedHashMap<>();
        Map<Integer,String> tm = new TreeMap<>();

        for (int i = 5; i >= 1; i--) {
            hm.put(i, "Emp" + i);//Sorts randomly i.e no particular order
            lhm.put(i, "Emp" + i);//Sorts in insertion order
            tm.put(i, "Emp" + i);//Sorts in natural order
        }

        System.out.println("HashMap: " + hm);
        System.out.println("LinkedHashMap: " + lhm);
        System.out.println("TreeMap: " + tm);
    }
}