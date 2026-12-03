package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TerminalOps {
    public static void main(String[] args) {
        //Collect
        List<Integer> arr= Arrays.asList(1,2,3);
        arr.stream().skip(1).toList();

        //forEach
        arr.stream().forEach(System.out::println);

        //reduce : Combines elements to produce a single result
        Optional<Integer>optionalInteger=arr.stream().reduce((x,y)->x+y);
        System.out.println(optionalInteger.get());

        //Count

        //anyMatch , allMath , noneMatch

    }

}
