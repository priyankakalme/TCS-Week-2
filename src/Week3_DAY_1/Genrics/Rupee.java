package Week3_DAY_1.Genrics;

public class Rupee<T>{

    T value;

    public Rupee(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Rupee{" +
                "value=" + value +
                '}';
    }
}
