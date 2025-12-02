package Week3_DAY_5;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class deserialization {

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        FileInputStream fis= new FileInputStream("myaaccount.java");
        ObjectInputStream ois= new ObjectInputStream(fis);
        Account ref= (Account) ois.readObject();
        System.out.println(ref.getName());

    }
}
