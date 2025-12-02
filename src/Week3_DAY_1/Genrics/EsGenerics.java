package Week3_DAY_1.Genrics;

import java.util.*;

public class EsGenerics {


    static  void m3(List <? super  Integer> list){
  list.add(10);
 /* for(Integer i: list){
      System.out.println(i);
  }*/
    }

    static void m2(List<? extends Number> list){
        /* for(Integer i: list){

         }*/
        //list.add(new Object());
      //  list.add(Integer.valueOf(90));
           for(Number i: list){
               System.out.println(i);
         }
    }
    static void m1(List<Object> list){

    }

    static void m(List<?> list){

    }
    public static void main(String[] args) {
        ArrayList<Byte> b1= new ArrayList<>();
      //m3(b1);

        ArrayList<Integer>ai=new ArrayList<>();
        ai.add(100);
        ai.add(200);
        ai.add(567);

        m2(ai);
        ArrayList<String> al1= new ArrayList<>();
        m(al1);

        //m1(al1);//only object Ele allowed

        ArrayList<Integer> al2= new ArrayList<>();
        m(al2);
        m3(al2);//super type
        ArrayDeque<String> ad1= new ArrayDeque<>();
      //  m(ad1);
        ArrayList<Object> obj2= new ArrayList<>();
//m2(obj2);
        ArrayList obj3= new ArrayList<>();
        //obj3.add("kk");
      // m2(obj3);

        //  ad1.containsAll()
       // ArrayDeque<Object> ad2= new ArrayDeque<>();
       // ArrayDeque<String> ad3= new ArrayDeque<Object>();
       // ArrayDeque<Object> ad4= new ArrayDeque<String>();
      //  Deque<Object> ad7= new ArrayDeque<>();


       // ad2.add("hello");
    }
}
