package Code_Smells;

public class Extract_Class {
    public static void main() {
        Address address = new Address(
                "123 Main Street",
                "Dhaka",
                "1207"
        );

        Person person = new Person(
                "Nazmul Alam",
                "017XXXXXXXX",
                address
        );

        System.out.println(person.getName());
        System.out.println(person.getPhoneNumber());
        System.out.println(person.getFullAddress());
    }
}

class Address {
    private String street;
    private String city;
    private String zipcode;

    public Address(String street, String city, String zipcode) {
        this.street = street;
        this.city = city;
        this.zipcode = zipcode;
    }

    public String getFullAddress() {
        return street + ", " + city + ", " + zipcode;
    }
}

class Person {
    private String name;
    private String phonenumber;
    private Address address;

    public Person(String name, String phonenumber, Address address) {
        this.name = name;
        this.phonenumber = phonenumber;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phonenumber;
    }

    public String getFullAddress() {
        return address.getFullAddress();
    }
}
