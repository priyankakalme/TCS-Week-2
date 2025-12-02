package Week3_DAY_3.Lambdas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;

public class TestConsumer {

    public static void main(String[] args) {

        ArrayList<String> al= new ArrayList<>();
        al.addAll(Arrays.asList("java","python","ruby","scala"));

       Consumer<ArrayList<String>>con=(al1)->{
           for(String s:al1){
               System.out.println(s);
           }
       };
       con.accept(al);
    }

}
