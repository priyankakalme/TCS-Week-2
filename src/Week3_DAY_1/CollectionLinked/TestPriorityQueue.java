package Week3_DAY_1.CollectionLinked;

import java.util.*;

public class TestPriorityQueue {
    public static void main(String[] args) {

        PriorityQueue<Integer>  priorityQueue= new PriorityQueue<>();

        priorityQueue.offer(Integer.valueOf(2));
        priorityQueue.offer(Integer.valueOf(7));
        priorityQueue.offer(Integer.valueOf(1));
        priorityQueue.offer(Integer.valueOf(6));
        priorityQueue.offer(Integer.valueOf(3));
        priorityQueue.offer(Integer.valueOf(5));
        priorityQueue.offer(Integer.valueOf(8));


        for(int i=0;i<priorityQueue.size();i++){
            //System.out.println(priorityQueue.peek());
            System.out.println(priorityQueue.poll());
            System.out.println(priorityQueue.element());
            System.out.println(priorityQueue);
        }
       // List<Integer> norm= new LinkedList<>(priorityQueue);
      //  System.out.println(norm);
        //System.out.println(priorityQueue.size());
        //System.out.println(priorityQueue);

       /* Iterator<Integer> iter=priorityQueue.iterator();
        while(iter.hasNext()){
            System.out.println(iter.next());
        }*/

    }
}
