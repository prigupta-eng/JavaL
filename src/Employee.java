class Employee {
    private final String name;
    private final int id;

    // Constructor 1 (No-arg)
    Employee() {
        this("Unknown", 0); // Calls Constructor 2
        System.out.println("No-arg constructor called");
    }

    // Constructor 2 (Parameterized)
    Employee(String name, int id) {
        this.name = name;
        this.id = id;
        System.out.println("Parameterized constructor called");
    }
}

