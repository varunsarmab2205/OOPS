class TrafficLight {
    // Attributes
    private String color;
    private int durationSeconds;

    // Constructor
    public TrafficLight(String color, int durationSeconds) {
        this.color = color.toLowerCase();
        this.durationSeconds = durationSeconds;
    }

    // Method to change the color
    public void changeColor(String newColor) {
        this.color = newColor.toLowerCase();
        System.out.println("Traffic light color changed to: " + this.color.toUpperCase());
    }

    // Method to check if the light is red
    public boolean isRed() {
        return this.color.equals("red");
    }

    // Method to check if the light is green
    public boolean isGreen() {
        return this.color.equals("green");
    }

    // Getter for duration
    public int getDuration() {
        return durationSeconds;
    }

    // Setter for duration
    public void setDuration(int durationSeconds) {
        this.durationSeconds = durationSeconds;
        System.out.println("Traffic light duration updated to: " + this.durationSeconds + " seconds.");
    }
}

// 
