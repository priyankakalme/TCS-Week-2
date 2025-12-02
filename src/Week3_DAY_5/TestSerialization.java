package Week3_DAY_5;

import java.io.*;

public class TestSerialization {

    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        Account a1= new Account(101,"Priyanka",2000);
        Account a2= new Account(102,"Avinash",4000);


        FileOutputStream fos= new FileOutputStream("myaaccount.java");
        ObjectOutputStream oos= new ObjectOutputStream(fos);

        oos.writeObject(a1);
        oos.close();
        fos.close();
//deserilzable


    }
}
