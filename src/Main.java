void main() {//Unnamed class
    //Unnamed classes, a preview feature since Java 21, allow you to write simple,
    // top-level programs without the traditional public static void main(String[] args) method
    // or an explicit class declaration
    System.out.println("Hello,I'm Vinoothna");
    greet();
    int count = 0;
    List<String> names = List.of("Alice", "Bob", "Charlie");
    //Unnamed variables (denoted by _) are placeholders for declarations whose value is not used,
    // improving code readability and explicitly communicating intent.
    for (String _ : names) { // Unnamed variable _
        count++;
    }
    System.out.println("Total items counted: " + count);
}

    String greeting = "Welcome";

    void greet(){
        System.out.println(greeting);
    }

