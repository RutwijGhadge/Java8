package Streams;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        // Object is Stored in the heap memory
        // Reference variable e1 is stored in the stack : along with the object address from the heap memory

        //In the method area only the variable names are stored as the blue print of the class
        //only in the heap area the value and name of the instance variable is stored
        //static instance variables are not stored in the heap area
    }
}
