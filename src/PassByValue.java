//5. Write a program to prove that Java follows pass by value: -
//        Pass a primitive variable to a method and modify it.
//        Pass an object to a method and modify its internal state.
//        Print values before and after method calls.

class Student {
    int marks;
}

public class PassByValue {

    static void changeNumber(int num) {
        num = 50;   // only changes local copy
    }

    static void changeMarks(Student s) {
        s.marks = 80;   // changes object data
    }

    public static void main(String[] args) {

        int x = 10;
        Student st = new Student();
        st.marks = 40;

        System.out.println("Before changing number: " + x);
        changeNumber(x);
        System.out.println("After changing number: " + x);

        System.out.println("Before changing marks: " + st.marks);
        changeMarks(st);
        System.out.println("After changing marks: " + st.marks);
    }
}