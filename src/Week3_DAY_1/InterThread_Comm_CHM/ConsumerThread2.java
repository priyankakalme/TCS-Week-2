package Week3_DAY_1.InterThread_Comm_CHM;

public class ConsumerThread2 implements Runnable{

   // String name;
    Inventory inventory;

    public ConsumerThread2() {
    }

    /*public ConsumerThread2(String name, Inventory inventory) {
        this.name = name;
        this.inventory = inventory;
    }*/

    @Override
    public void run() {
            inventory.consume();
    }

}
