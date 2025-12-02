package Week3_DAY_3.Lambdas;

import java.util.UUID;
import java.util.function.Supplier;

public class TestSuppiler {
    public static void main(String[] args) {
        //UUID uuid= new UUID();
        Supplier<String> uuid= ()->{
            UUID uuid1= new UUID(423344,88777);
            return  uuid1.toString();
       };
        System.out.println(uuid.get());
    }
}
