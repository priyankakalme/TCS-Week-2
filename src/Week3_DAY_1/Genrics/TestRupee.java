package Week3_DAY_1.Genrics;


import java.util.List;

public class TestRupee {


    static<T> void method2(T temp){
        return;
    }
    static<T> void method2(T temp,int x){
        return;
    }
    static<T> T method(T temp){
        return  temp;
    }
    static<T> T method(T temp,int x){
        return  temp;
    }
  //not allowed ---------

  /*  static  void method(List<String> list){
        return;
    }
    static  void method(List<Number> list){
        return;
    }*/

    public static void main(String[] args) {


        System.out.println(method("Helooo"));
        System.out.println(method(12.4444));
        System.out.println(method(new Object()));


        Rupee<Integer> rint= new Rupee<>(10);

        Rupee<String> rstring= new Rupee<>("priyanka");

        System.out.println(rint);
        System.out.println(rint.getValue());


    }
}
