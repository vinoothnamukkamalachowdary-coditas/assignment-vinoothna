class TextBlock {
    public static void main(String[] args) {
        //Used for handling multiline text without explicitly using the escape sequences
        //automatic indentation handling
        //improves readability
        String output = """
                    Name : "Vinoothna"
                    Phone : 6458726593
                    Address : "Hyderabad,Miyapur"
                """.formatted("Name","Phone","Address");//allow easy value substitution in a text block
        System.out.println(output);
    }
}