import java.io.*;

class VowelCount {
    public static void main(String[] args) throws Exception {

        File file = new File("src/data.txt");
        FileReader fr = new FileReader(file);

        int ch, count = 0;

        while ((ch = fr.read()) != -1) {
            char c = Character.toLowerCase((char) ch);
            if ("aeiou".indexOf(c) != -1) {
                count++;
            }
        }

        System.out.println("Vowels count = " + count);
        fr.close();
    }
}