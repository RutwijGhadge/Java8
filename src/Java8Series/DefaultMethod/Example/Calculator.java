package Java8Series.DefaultMethod.Example;

public interface Calculator {
    default int operate(int a , int b){
        return a+b;
    }
}
