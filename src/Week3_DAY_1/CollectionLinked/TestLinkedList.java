package Week3_DAY_1.CollectionLinked;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class TestLinkedList {

    public static void main(String[] args) {

        LinkedList<String> data= new LinkedList<>();

        data.add("one");
        data.add("two");
        data.add("three");
        data.add("four");
        data.add("four");
        data.add("five");
        data.add("");
        data.add(null);

        System.out.println(data.size());
        System.out.println(data);

        LinkedList<String> revData=data.reversed();//not inline
        System.out.println(revData);

       ListIterator<String> lit= revData.listIterator();
        //fail fast-fail safe
       while (lit.hasNext()){
           String str=lit.next();
          // revData.add(str+"modified inside itrator");
           //revData.remove();
       }
       // System.out.println(revData);

       Iterator<String> itnormal= revData.descendingIterator();
        while (itnormal.hasNext()){
            String str=itnormal.next();
            // revData.add(str+"modified inside itrator");
            //revData.remove();
            System.out.println(str);
        }
        ArrayList<String> al= new ArrayList<>();
        //Iterator<String> iter=
        System.out.println("------------Doubly linkelist");

        //DoubleLinkedList<String>



    }
}
