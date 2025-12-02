package Week3_DAY_3.Lambdas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Predicate;

public class TestPredicate {
    public static void main(String[] args) {


        Predicate<String> lenp=(str)->{return  str.length()>=8;};

        boolean result= lenp.test("tomay dou");
        System.out.println(result);

        ArrayList<String> al= new ArrayList<>();
        al.addAll(Arrays.asList("java","python","ruby","scala"));

        for(String s:al){
            System.out.println(s +" has length:->>= " +lenp.test(s) );
        }
    }
}
