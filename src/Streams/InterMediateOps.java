package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class InterMediateOps {
    public static void main(String[] args) {
        //Intermediate Operations Converts one stream into another Stream
        //They are Lazy , meaning they don't execute until a terminal operation is invoked.

        //1. Filter
        List<String>list= Arrays.asList("Akshay","anand","Ram","Shyam","Ghanashyam");
        long count= list.stream().filter(x->x.toLowerCase().startsWith("a")).count();
        System.out.println(count);

        //2. Map
        Stream<String> stringStream=list.stream().map(String::toUpperCase);
        System.out.println(stringStream.toList());

        //3. Sorted
        Stream<String>sortedUsingComparator=list.stream().sorted((a,b)-> a.length()-b.length());
        System.out.println(sortedUsingComparator.toList());

        //4.Distinct
        long counts=list.stream().distinct().count();
        System.out.println(counts);

        //5.Limit

    }
}
