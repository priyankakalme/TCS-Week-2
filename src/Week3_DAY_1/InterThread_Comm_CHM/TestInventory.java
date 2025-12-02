package Week3_DAY_1.InterThread_Comm_CHM;

public class TestInventory {
    public static void main(String[] args) {

        Inventory inventory= new Inventory();
        Inventory inventory1= new Inventory();

        ProducerThread producerThread= new ProducerThread("Producer Thread",inventory);
      ConsumerThread consumerThread= new ConsumerThread("Consumer Thread",inventory1);

       // ConsumerThread2 consumerThread2= new ConsumerThread2();
       // Thread t1= new Thread(consumerThread2,"Consumer Thread");
        producerThread.start();
        consumerThread.start();
       // t1.start();


    }
}
