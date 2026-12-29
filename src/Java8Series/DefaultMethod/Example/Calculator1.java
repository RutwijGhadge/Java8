package Java8Series.DefaultMethod.Example;

public interface Calculator1 {
    default int operate(int a , int b){
        return a*b;
    }
}
