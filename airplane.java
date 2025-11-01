public class airplane {
    // Attributes
    private String flightNumber;
    private String destination;
    private String departureTime;
    private boolean isDelayed;

    // Constructor
    public airplane(String flightNumber, String destination, String departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.isDelayed = false; // Initial status is not delayed
    }

    // Method to check flight status
    public String checkFlightStatus() {
        if (isDelayed) {
            return String.format(
                "Flight %s to %s is DELAYED. Departure: %s.",
                flightNumber, destination, departureTime
            );
        } else {
            return String.format(
                "Flight %s to %s is ON TIME. Departure: %s.",
                flightNumber, destination, departureTime
            );
        }
    }

    // Method to set a flight delay
    public void delayFlight(boolean delayStatus) {
        this.isDelayed = delayStatus;
    }

    // Main method for testing
    public static void main(String[] args) {
        airplane flight1 = new airplane("AA123", "New York", "10:30 AM");

        // Print initial status
        System.out.println(flight1.checkFlightStatus());

        // Set the flight as delayed
        flight1.delayFlight(true);

        // Print updated status
        System.out.println(flight1.checkFlightStatus());
    }
}
