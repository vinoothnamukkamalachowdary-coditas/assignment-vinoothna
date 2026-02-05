//10.Create a class Student with fields:-
//• id
//• name
//• marks
//• Store multiple Student objects in an ArrayList and:-
//o Sort students by marks using Comparable
//o Sort students by name using Comparator
//o Print the sorted results

import java.util.*;

class Students implements Comparable<Students> {
    int id;
    String name;
    int marks;

    Students(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Sort by marks (ascending by default)
    @Override // Good practice to use @Override
    public int compareTo(Students s) {
        // Return a negative integer, zero, or a positive integer as this object
        // is less than, equal to, or greater than the specified object.
        return this.marks - s.marks;
        // For descending order: return s.marks - this.marks;
    }
}

public class StudentSort {
    public static void main(String[] args) {

        ArrayList<Students> list = new ArrayList<Students>();
        list.add(new Students(1, "Vinoo", 70));
        list.add(new Students(2, "Dhanu", 90));
        list.add(new Students(3, "Abhi", 60));

        // Sort by marks (using the default compareTo method in the Student class)
        Collections.sort(list);
        System.out.println("By Marks (Ascending):");
        for (Students s : list) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }

        // Sort by name (using an anonymous inner class implementing Comparator)
        Collections.sort(list, new Comparator<Students>() {
            @Override
            public int compare(Students s1, Students s2) {
                return s1.name.compareTo(s2.name);
            }
        });

        // As an alternative using Java 8 lambda expression (cleaner syntax):
        // Collections.sort(list, (s1, s2) -> s1.name.compareTo(s2.name));

        System.out.println("\nBy Name (Ascending):");
        for (Students s : list) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}
