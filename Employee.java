class Employee {
    protected double salary = 50000.0; // Default salary

    // Method 1: work()
    public void work() {
        System.out.println("Employee is performing general job duties.");
    }

    // Method 2: getSalary()
    public double getSalary() {
        return salary;
    }
}

class HRManager extends Employee {
    public HRManager() {
        this.salary = 75000.0; // HR Manager has a higher default salary
    }

    // Overriding work() method
    @Override
    public void work() {
        System.out.println("HRManager is overseeing human resources operations.");
    }

    // New method: addEmployee()
    public void addEmployee() {
        System.out.println("HRManager is adding a new employee to the system.");
    }
}

// 