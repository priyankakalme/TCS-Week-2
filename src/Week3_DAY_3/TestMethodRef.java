package Week3_DAY_3;

import java.util.ArrayList;
import java.util.Arrays;

interface Unknown{
    void m();

}

class Other {
    public  int x(){
        System.out.println("from x");
        return 0;
    }

    public  static void y(){
        System.out.println("return from static");
    }
}
public class TestMethodRef {
  /*  static int m(int a,int b){
        return a+ b;
    }*/
    public static void main(String[] args) {


       // m(m(10,23),m(12,23));
      Other o= new Other();
      Unknown uk =o::x;
      uk.m();


      uk=Other::y;
      uk.m();

        ArrayList<String> al = new ArrayList<>();
        al.addAll(Arrays.asList("java", "python", "ruby", "scala"));
        al.forEach(System.out::println);
    }

}



