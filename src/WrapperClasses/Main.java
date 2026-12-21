package WrapperClasses;

public class Main {
    public static void main(String[] args) {
        int a = 10;
        Integer a1 = Integer.valueOf(a); //manual Boxing
        Integer b = a; //Auto Boxing


        int d = a1.intValue();  //manual Unboxing
        int c= b; //Auto unboxing


        //convert string to int
        String number = "10";
        Integer val = Integer.valueOf(number);  //converts String to wrapper Integer
        int z = Integer.parseInt(number);  //converts string to primitive int

        //convert int to String
        //Primitive to Primitive conversion is not possible (int -> String)
        //we can convert wrapper to primitive (Integer -> String)
        int vals = 20;
        String value = val.toString();

        //Methods in case of Wrapper data types
        Integer a0= 10;
        Integer a2 = 20;
        System.out.println(a0.compareTo(a2));   // 0 , 1, -1 : o/p
        System.out.println(Integer.max(a0,a2));
        System.out.println(Integer.min(a0,a2));
        System.out.println(Integer.sum(a0,a2));


        String s1 = "Rutwij";
        String s2 = "Rutwij";
        System.out.println(s1==s2); //Comparing References.
        //true : both s1 & s2 are pointing to the same String object from the String constant pool.
        System.out.println(s1.equals(s2));


        String city1 = new String("Delhi");
        String city2 = new String("Delhi");
        System.out.println(city2 == city1);
        //two objects are created in the Heap Space but only one copy is saved in the string Constant pool

        System.out.println(city1.equals(city2));
        //uses the equals method from the String class : own implementation of equals() function under the String class
        //compares word by word value in equals




    }
}

