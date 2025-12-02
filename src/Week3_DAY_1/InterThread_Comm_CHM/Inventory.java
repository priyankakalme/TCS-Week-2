package Week3_DAY_1.InterThread_Comm_CHM;

public class Inventory {

    private  int[] stock= new int[5];
    int position=0;
    int item=0;

   synchronized public void produce(){
        //add to the array
       if(item==0){
           for(int i=0;i<stock.length;i++) {
               stock[i] = item + 1;
               System.out.println(item+1 + " Item produced");
               item++;
           }
           notify();
           ///movie other thread from waiting state
       }
       try {
           wait(3000);
       } catch (InterruptedException e) {
          // throw new RuntimeException(e);
           e.printStackTrace();
       }

   }

    synchronized public  void consume(){
       if(item!=0){
           for(int i=0;i<stock.length;i++){
               System.out.println( stock[i] + " consumed");
               item--;
           }
           notify();

       }
         try {
             wait();
         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }

     }
}
