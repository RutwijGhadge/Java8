package MasterCard.Equals_HashCode;

import java.util.Objects;

public class Employee {
    public String name;
    public long id;

    public Employee(String name, long id) {
        this.name = name;
        this.id = id;
    }

    public Employee() {
    }

    //we have overridden the equals method from the Object class
    //to give our own implementation
    @Override
    public boolean equals(Object obj) {
        Employee e1 = (Employee) obj;
        return (this.id==e1.id && this.name.equals(e1.name));
    }

    @Override
    public int hashCode() {
        return Objects.hash(id,name);
    }
}
