class Address {
    String city;
    Address(String city) {
        this.city = city;
    }
}

class Person {
    String name;
    Address address;

    Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }
}


public class DeepVsShallowCopy {
    static void main() {
        Address addr = new Address("Delhi");
        Person p1 = new Person("Priyanshu", addr);

// Shallow copy
//        Person p2 = p1;

//        p2.address.city = "Mumbai";
//
//        System.out.println(p1.address.city);
        Person p2 = new Person(
                p1.name,
                new Address(p1.address.city)
        );

        p2.address.city = "Mumbai";

        System.out.println(p1.address.city); // Delhi 😌
    }
}
