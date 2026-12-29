package Java8Series.StaticMethods;

public class CreditCard implements Payment{
    @Override
    public void add(int a, int b) {
        System.out.print("addition:"+ a+b);
    }
}
