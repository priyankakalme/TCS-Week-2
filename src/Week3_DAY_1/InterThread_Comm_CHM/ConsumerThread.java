package Week3_DAY_1.InterThread_Comm_CHM;

public class ConsumerThread extends Thread{

    String name;
    Inventory inventory;

    public ConsumerThread() {
    }

    public ConsumerThread(String name, Inventory inventory) {
        super();
        this.name = name;
        this.inventory = inventory;
    }
    public void run(){
            inventory.consume();

    }
}
