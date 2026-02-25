public class UnnamedClass {
    public static void main(String[] args) {

        var obj = new Object() {
            void greet() {
                System.out.println("Hello from unnamed class");
            }
        };

        obj.greet();
    }
}