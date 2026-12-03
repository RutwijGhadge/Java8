package Features;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        //Streams
        // Java 8 -> Minimal Code , Functional programming
        // Java 8 -> Lambda Expression , Streams , Date & Time API
        //Lambda Expression -> Anonymous Function ( No Name , No Return Type , No Access Modifier)

        Thread t1=new Thread(()->System.out.println("Hello"));
        MathOperation addOperation=(a, b)-> a+b;
        MathOperation subOperation=(a, b)-> a-b;
        MathOperation multiplyOperation=(a, b)-> a*b;
        System.out.println(addOperation.Operation(2,3));

        //Predicate : Functional Interface -> Boolean Valued Function -> contains only one abstract method :
        // can contain multiple default methods & multiple static methods.
        Predicate<Integer>isBoolean= x->x%2==0;
        System.out.println(isBoolean.test(4));

        //Predicate can hold a method/function
        Predicate<String>isStartingWithA= x->x.toLowerCase().startsWith("a");
        Predicate<String>isEndingWithT=x->x.toLowerCase().endsWith("t");
        //we can combine these two conditions
        Predicate<String>ands=isStartingWithA.and(isEndingWithT);
        System.out.println(ands.test("Anant"));

        //Predicate Evaluates a condition

        //Function -> This is also a Functional Interface
        //Works for you , Takes input and returns Output
        Function<Integer,Integer>doubleIt=x->x*2;
        Function<Integer,Integer>tripleIt=x->x*3;

        System.out.println(doubleIt.apply(20));
        System.out.println(doubleIt.andThen(tripleIt).apply(20));

        //identity() : Returns the same input as output
        Function<Integer,Integer>identity=Function.identity();
        System.out.println(identity.apply(5));

        //Consumer : Functional Interface -> Doesn't Return Anything
        Consumer<Integer>consumer= System.out::println;
        consumer.accept(50);


        //Supplier : Doesn't take any data but returns something
        Supplier<String>giveHelloWorld =()->"Hello World !!";
        System.out.println(giveHelloWorld.get());

        //Combined Example of Predicate , Consumer , Function , Supplier
        Predicate<Integer>isEven=x->x%2==0;
        Function<Integer,Integer>operation=x->x*4;
        Consumer<Integer>consume= System.out::println;
        Supplier<Integer>supplier=()->100;

        if(isEven.test(supplier.get())){
            consume.accept(operation.apply(supplier.get()));
        }

        //BiPredicate , BiConsumer , BiFunction
        BiPredicate<Integer,Integer>isSumEven=(x,y)->(x+y)%2==0;
        System.out.println(isSumEven.test(2,6));

        BiConsumer<Integer,String>consumer1= (x,y)->{
            System.out.println(x);
            System.out.println(y.toLowerCase());
        };
        consumer1.accept(10,"Niraj");

        BiFunction<String,String,Integer>biFunction=(x,y)-> x.length()+y.length();
        System.out.println(biFunction.apply("abc","pert"));

        //Method Reference : -> You can use the method without invoking it & In place of Lambda Expression.
        List<String> students= Arrays.asList("Ram","Shyam","Ghanshyam");
        students.forEach(System.out::println);
        students.forEach(System.out::println);

        //Constructor Reference
        List<String>names=Arrays.asList("A","B","C");
        List<MobilePhone>mobilePhones=names.stream().map(MobilePhone::new).toList();
    }
}


/*
Lambda expressions are used to implement Functional Interfaces(Interface that contains only one abstract method).
ex : Runnable , Callable
 */