package Week3_DAY_1.CollectionLinked;

import java.util.concurrent.ConcurrentHashMap;

public class TestConcurrHashMap {

    public static void main(String[] args) {

        ConcurrentHashMap<String,String> concurrentHashMap=new ConcurrentHashMap<>();

        concurrentHashMap.put("one","Apple");
        concurrentHashMap.putIfAbsent("two","Samsung");
        concurrentHashMap.putIfAbsent("three","Blackberry");
        concurrentHashMap.putIfAbsent("four","Nokia");
        concurrentHashMap.putIfAbsent("five","Motorola");
        concurrentHashMap.putIfAbsent("eon","Mac");
        concurrentHashMap.putIfAbsent("one","hp1");
     //  concurrentHashMap.putIfAbsent("pri",null);
       // concurrentHashMap.putIfAbsent(null,"www");
        concurrentHashMap.putIfAbsent(" ","wwww");




        System.out.println(concurrentHashMap.size());
        System.out.println(concurrentHashMap);

        concurrentHashMap.replace("xyz","something");
        System.out.println(concurrentHashMap);
        concurrentHashMap.replace("eon","Mac","MacBook");
        System.out.println(concurrentHashMap);
        System.out.println("----");
       // concurrentHashMap.replace("eon","MacBook",null);
       // System.out.println(concurrentHashMap);
      //  concurrentHashMap.put("eon",null);
      //   System.out.println(concurrentHashMap);


    }
}
