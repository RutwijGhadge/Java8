package Java8Series.DefaultMethod.Example;

public class Child implements Calculator,Calculator1{

    @Override
    public int operate(int a, int b) {
        return Calculator.super.operate(a, b);
    }
}
