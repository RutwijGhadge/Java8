package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {
        //Introduced in Java 8
        //Process Collections of data in a functional and declarative manner
        //Simplify Data Processing
        //Embrace Functional Programming
        //Improve Readability
        //Enable easy Parallelism

        //How to Use Streams ?
        //Source , Intermediate Operations , Terminal Operations.

        List<Integer> numbers= Arrays.asList(1,4,5,2,78,94,3);
        System.out.println(numbers.stream().filter(x->x%2==0).count());

        //Creating Streams
        //1. From Collections
        List<Integer> list= Arrays.asList(1,4,5,2,78,94,3);
        Stream<Integer> st= list.stream();

        //2. From Arrays
        String[] array= {"a","b","c"};
        Stream<String>stringStream= Arrays.stream(array);

        //3.Using Stream.of()
        Stream<String>stream=Stream.of("a","b","c","d");

        //Infinite Streams
        Stream<Integer>stream1=Stream.generate(()->1).limit(100);

        System.out.println(Runtime.getRuntime().availableProcessors());
    }
}
