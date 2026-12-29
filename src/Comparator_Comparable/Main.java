package Comparator_Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee(1,"Sanchit",25);
        Employee e2 = new Employee(2,"Kunal",21);
        Employee e3 = new Employee(3,"Sumit",28);
        Employee e4 = new Employee(4,"PushP",31);
        Employee e5 = new Employee(5,"Manas",18);

        List<Employee>employees = new ArrayList<>();
        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);
        employees.add(e5);

        Collections.sort(employees,(a,b)->{
            if(a.getAge()==b.getAge())
                return 0;
            else if(a.getAge()>b.getAge())
                return 1;
            else
                return -1;
        });

        //Collections.sort(employees);
        print(employees);
    }

    public static void print(List<Employee>employees){
        for(Employee employee:employees){
            System.out.println(employee.toString());
        }
    }
}

//Comparable -> compareTo(T a) : only 1 argument
//Comparator -> compare(Ta , Tb) : 2 arguments
/*
In case of Comparable : we have to implement the interface , Override the compareTo method and use the custom logic as per the requirement
In case of Comparator : don't have to implement or override the method
                      : It is a Functional Interface where only one method doesn't have the implementation logic - we have to provide that implementation
                      : We can use the lambda function to implement the functional Interface.

If we are using both Comparable and Comparator - then Comparator takes the precedence over Comparable
 */
