package Java8Series.StaticMethods;

public interface Payment {
    static void print(){
        System.out.print("From the Static Method");
    }

    void add(int a,int b);
}
