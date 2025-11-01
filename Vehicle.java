class Vehicle {
    // Base class method
    public void drive() {
        System.out.println("Vehicle is being driven normally.");
    }
}

class Car extends Vehicle {
    // Overriding the drive() method
    @Override
    public void drive() {
        System.out.println("Repairing a car."); // Specific implementation as requested
    }
}

// 
