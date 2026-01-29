class StringCompressed {
    public static void main(String[] args) {

        String s = "aaabbcccdd";

        for (int i = 0; i < s.length(); i++) {
            int count = 1;

            // count same characters
            while (i < s.length() - 1 && s.charAt(i) == s.charAt(i + 1)) {
                count++;
                i++;
            }

            // print character and its count
            System.out.print(s.charAt(i) + "" + count);
        }
    }
}