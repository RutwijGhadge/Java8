package Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PractiseExample {
    public static void main(String[] args) {
        //---------------------------------------Flatmap Examples---------------------------------------
        List<List<Integer>> lists = List.of(
                List.of(1, 2),
                List.of(3, 4),
                List.of(5, 6)
        );

        List<Integer>ans = new ArrayList<>();
        ans= lists.stream().flatMap(List::stream).toList();
        System.out.println(ans);


       List<String>sentence = List.of("Java is easy","Streams are powerful");
       List<String>result = sentence.stream().flatMap(s-> Arrays.stream(s.split(" "))).toList();
       System.out.println("Result:"+ result);

       List<List<Integer>> list = List.of(List.of(1,2,3),List.of(2,3,4),List.of(4,5));
       List<Integer>answer = list.stream().flatMap(List::stream).distinct().toList();

       List<String>words = List.of("cat","dog");
       List<String>results = words.stream().flatMap(w-> w.chars().mapToObj(c-> String.valueOf((char) c))).toList();
       System.out.println("Results:"+results);

        List<Employee> employees = List.of(
                new Employee("A", List.of("Java", "SQL")),
                new Employee("B", List.of("Kafka", "Docker"))
        );

        List<String>res= employees.stream().flatMap(a->a.Skills.stream()).toList();
        System.out.println("Skills:"+res);
    }
}
