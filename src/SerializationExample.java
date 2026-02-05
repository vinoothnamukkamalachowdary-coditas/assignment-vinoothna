//8. Create a class User that implements Serializable with fields: -
//        username
//        password (marked as transient)
//        email
//        Serialize the object to a file.
//        Deserialize it and print all field values.
//        Explain why the password value is not restored.

import java.io.*;

class User implements Serializable {
    String username;
    transient String password;
    String email;

    User(String u, String p, String e) {
        username = u;
        password = p;
        email = e;
    }
}

public class SerializationExample {
    public static void main(String[] args) throws Exception {

        User u1 = new User("vino", "12345", "vino@gmail.com");

        ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream("user.txt"));
        out.writeObject(u1);
        out.close();

        ObjectInputStream in =
                new ObjectInputStream(new FileInputStream("user.txt"));
        User u2 = (User) in.readObject();
        in.close();

        System.out.println(u2.username);
        System.out.println(u2.password); // null
        System.out.println(u2.email);
    }
}