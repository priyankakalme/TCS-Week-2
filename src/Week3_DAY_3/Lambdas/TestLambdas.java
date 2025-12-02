package Week3_DAY_3.Lambdas;



@FunctionalInterface
interface Convert<T>{

    double toRupee(T doller);

}
@FunctionalInterface
interface  Compute{

    //public double product(double a,double b);

    public  int addition(int a,int b);
    public static void m(){
        System.out.println("from m1");
    }

    public default  void m1(){
        System.out.println("from default m1");
    }
   // public default  void m12();

}
public class TestLambdas {

    public static void main(String[] args) {

   /* Compute c= new Compute() {
       /* @Override
        public double product(double x, double y) {
            return x*y;
        }

        @Override
        public int addition(int a, int b) {
            return a+b;
        }
    };
*/
        //System.out.println(c.product(2,3));
       // System.out.println(c.addition(2,3));

        Compute com1=(int p,int q)->{return  p +q;};
        System.out.println(com1.addition(2,7));

     Convert<Double> convert1=(d)->{return d*72;};
     System.out.println(convert1.toRupee(2.6));


        Runnable r=()-> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
      //  r.run();
        new  Thread(r).start();





    }
}
