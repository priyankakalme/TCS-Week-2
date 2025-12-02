package Week3_DAY_3.Optiona;

import java.util.Optional;

public class TestOptional {


    static void method1(Optional<String> op){

    }


    static String method2(Optional<String> op){
        if(op.isPresent()){
            return  op.get();
        }else {
            return op.orElse("string not inilisles");
        }
    }

  static   public  Optional<Integer> method3(Optional<Integer> op){
       if(op.isPresent()) {

            int i=op.get();
            Optional<Integer> temp=Optional.ofNullable(i++);
            return  temp;

        }else
        return  op;
    }

    public static void main(String[]  args) {
        System.out.println(method3(Optional.ofNullable(10)).get());
        Optional<String> op= Optional.ofNullable("String literal");
        String res=method2(op);
        System.out.println(res);
        Optional<String> op1= Optional.ofNullable("abc");
       // Optional<String> op1= Optional.of(null);

        String res2=method2(op1);
        System.out.println(res2);



      //  Optional<String> op1= Optional.of(null);
       // System.out.println(op1.get());

        //Optional<Integer> op2= Optional.ofNullable(null);
        //System.out.println(op2.get());


        /*Optional<String> op11= Optional.of(new String("Test"));

       if( op11.isPresent()){
            System.out.println(op11.get());
        }else{
           System.out.println("can not perform operation");
       }

        Optional<Integer> op22= Optional.ofNullable(null);
        if( op22.isPresent()){
            System.out.println(op22.get());
        }else{
            System.out.println("Object not initialed");
        }

        Optional<Integer> op3= Optional.ofNullable(Integer.valueOf(10));
        System.out.println(op3.get());*/


    }
}
