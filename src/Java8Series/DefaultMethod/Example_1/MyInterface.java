package Java8Series.DefaultMethod.Example_1;

public interface MyInterface {
    default void print(){
        System.out.print("This is a Default Method.");
    }
}
