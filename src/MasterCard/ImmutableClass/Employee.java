package MasterCard.ImmutableClass;

public final class Employee {
    //Name, Salary , Address
    private final String name;
    private final long salary;
    private final Address address;

    public Employee(String name, long salary, Address address) {
        this.name = name;
        this.salary = salary;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public long getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", address=" + address +
                '}';
    }

    public static void main(String[] args) {
        Address address1 = new Address("pune","MH",412411);
        Employee employee = new Employee("xyz",10000,address1);
        System.out.println(employee);
    }
}
