class person {
    // Attributes
    private String name;
    private int age;

    // Constructor to set attributes
    public person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display info
    public void printDetails() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// 