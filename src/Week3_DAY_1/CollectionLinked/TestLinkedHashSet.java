package Week3_DAY_1.CollectionLinked;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class TestLinkedHashSet {

    public static void main(String[] args) {


        //list

        List<Integer> list= Arrays.asList(12,13,45,67,89,32,32);
        //remove duplicated from list -convert list to linkedhashset

        LinkedHashSet<Integer> lhsnumuni= new LinkedHashSet<>(list);

        System.out.println(lhsnumuni);
        LinkedHashSet<Integer> lhsNum= new LinkedHashSet<>();
        lhsNum.add(Integer.valueOf(10));
        lhsNum.add(3);
        lhsNum.add(Integer.valueOf(7));
        lhsNum.add(Integer.valueOf(26));
        lhsNum.add(Integer.valueOf(15));
        lhsNum.add(Integer.valueOf(25));
        lhsNum.add(Integer.valueOf(25));


        System.out.println(lhsNum.size());
        System.out.println(lhsNum);
        System.out.println("-------");//ask question
        List<Integer> listdup= new ArrayList<>(lhsNum);
        System.out.println(listdup);

    }
}
