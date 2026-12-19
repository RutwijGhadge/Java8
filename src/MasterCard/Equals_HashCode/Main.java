package MasterCard.Equals_HashCode;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.id = 1;
        e1.name = "Rahul";

        Employee e2 = new Employee();
        e2.id = 1;
        e2.name = "Rahul";


        System.out.println(e1.equals(e2));
        System.out.println(e1.hashCode()== e2.hashCode());


        String s1 = new String("Shivam G");
        String s2 = new String("Shivam G");
        System.out.println(s1.equals(s2));
        //Overrides the implementation of equals() method from the Object class & Provide its own Impl.


        HashSet<Employee>hs = new HashSet<>();
        hs.add(e1);
        hs.add(e2);
        System.out.println(hs.size());

        //if we override only equals methods as we did in Employee class : we got the o/p as 2 and not 1
        //so as per the contract we must override both equals and hashcode method
        //after overriding the Hashcode method - we will get the correct value as size=1

    }
    //equals & Hashcode belongs to the Object class : Parent class of all
    //if you check the equals() method it compares by using == : i.e it compares the references (Memory Address) of the objects

    //there are some structures or scenarios where both equals and hashcode methods are called.
    //Hashset, hashmap , hashtable
}
