package Week3_DAY_3.Lambdas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class TestBuildInFunctional {

    public static void main(String[] args) {


       Function<Integer,Integer> fun=(a)->{return  a*a;};
        System.out.println(fun.apply(5));

        ArrayList<String> al= new ArrayList<>();
        al.addAll(Arrays.asList("java","python","ruby","scala"));

        Function<String,String> ucf=(String str)->{return str.toUpperCase();};
        perform(al,ucf);

        Function<String,String> lcf=(String str)->{return str.toLowerCase();};
        perform(al,lcf);

        Function<String,Integer> lengf=(String s)->{ return  s.length();};
        perform2(al,lengf);
    }

    private static void perform2(ArrayList<String> al, Function<String, Integer> lengf) {
     for(String s:al){
         System.out.println(lengf.apply(s));
     }


    }

    static  void perform(List<String> list,Function<String,String> fun){
        for(String s: list){
            System.out.println(fun.apply(s));
        }
    }
}
