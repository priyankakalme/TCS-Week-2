package Week3_DAY_1.CollectionLinked;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Conversions {
    public static void main(String[] args) {

        String data[] = {"apple", "dell", "windows", "Lenovo", "hp"};

        Collection<String> col= List.of(data);

        ArrayList<String> al= new ArrayList<>( col);
        System.out.println(al);

        ArrayList<String> al2= new ArrayList<>( );
        Collections.addAll(al2,data);
        System.out.println(al2);

        String data2[]= new String[al2.size()];
        al2.toArray(data2);

        for(String s:data2){
            System.out.println(s);
        }



    }

}
