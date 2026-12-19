package MasterCard.ImmutableClass;

public class Address {
    //city , state , pincode
    private final String city;
    private final String state;
    private final long pincode;

    public Address(String city, String state, long pincode) {
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public long getPincode() {
        return pincode;
    }
}
