package Streams;


import java.util.List;

public class Employee {
    //Instance Variables : Heap Memory
    public String language;
    public List<String> Skills;

    public Employee(){
    }

    public Employee(String language, List<String> skills) {
        this.language = language;
        Skills = skills;
    }

    //static variable : Independent of the Object of this class : saved in the Method area along with the name and value of the variable
    static String name = " Rutwij Ghadge";

    public void workHours(){
        //local Variable : Stack Memory
        int hours=8;
        System.out.println(hours);
    }
}