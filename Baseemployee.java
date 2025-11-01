// Base Class
abstract class Baseemployee {
    protected String name;
    protected double salary;
    protected LocalDate hireDate;

    public Baseemployee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Method to calculate years of service
    public long calculateYearsOfService() {
        return ChronoUnit.YEARS.between(hireDate, LocalDate.now());
    }

    // Abstract method to be implemented by subclasses
    public abstract String getemployeeType();

    public String getName() { return name; }
    public double getSalary() { return salary; }
}

// Subclass for Permanent Employee
class Permanentemployee extends Baseemployee {
    public Permanentemployee(String name, double salary, LocalDate hireDate) {
        super(name, salary, hireDate);
    }

    @Override
    public String getemployeeType() {
        return "Permanent";
    }
}

// Subclass for Temporary Employee
class Temporaryemployee extends Baseemployee {
    public Temporaryemployee(String name, double salary, LocalDate hireDate) {
        super(name, salary, hireDate);
    }

    @Override
    public String getemployeeType() {
        return "Temporary";
    }
}

// 