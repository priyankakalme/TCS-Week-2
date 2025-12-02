package Week3_DAY_3.StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.*;

public class TestSTreams {

    public static void main(String[] args) {


        Predicate<Integer> predicate= (n)->{
            return (n%2==0);
        };

 IntStream.of(1,2,4,54,46)
                .filter(n->n%2==0)
                .map((n)-> (int) Math.pow(n,3))
               .forEach(System.out::println);

      Long b=IntStream.of(1,2,4,54,46)
                .filter(n->n%2==0)
                .map((n)-> (int) Math.pow(n,3))
                .count();


      List<String> stringlist= Arrays.asList("java","python","dotnet","ruby");


      Predicate<String> p=(s)->{return s.length()>4;};
      Function<String, String> fun= String::toUpperCase;
        Consumer<String> c= System.out::println;

        stringlist.stream()
                .filter(p)
                .map(fun)
                .forEach(c);


        List<String> langs= stringlist.stream()
                .filter(p)
                .map(fun)
                .toList();

        System.out.println("to list:- " +langs);
    }
}
