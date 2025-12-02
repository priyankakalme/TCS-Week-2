package Week3_DAY_1.CollectionLinked;

import java.util.ArrayDeque;
import java.util.Arrays;

public class TestAD {

    public static void main(String[] args) {

        ArrayDeque<Integer> ad= new ArrayDeque<>(Arrays.asList(12,23,4,56,7,8));

        System.out.println(ad);
        ad.offer(45);
        System.out.println(ad);
        ad.addFirst(1);
        System.out.println(ad);
        ad.addLast(90);
        System.out.println(ad);
        for(int i=0;i<9;i++){
            System.out.println(ad.poll());
        }
    }
}
