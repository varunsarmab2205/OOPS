class Employeesimple {
    // Attributes
    private String name;
    private String jobTitle;
    private double salary;

    // Constructor
    public Employeesimple(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    // Method to calculate annual bonus (example calculation)
    public double calculateAnnualBonus(double bonusRate) {
        return salary * bonusRate;
    }

    // Method to update salary
    public void updateSalary(double newSalary) {
        if (newSalary > this.salary) {
            this.salary = newSalary;
            System.out.println(name + "'s salary updated to: $" + newSalary);
        } else {
            System.out.println("New salary must be higher than the current salary.");
        }
    }

    public double getSalary() {
        return salary;
    }
}

// 
    

