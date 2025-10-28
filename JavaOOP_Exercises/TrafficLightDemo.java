class TrafficLight {
    private String color;
    private int duration; // in seconds

    // Constructor to initialize color and duration
    public TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    // Method to change the color and reset duration
    public void changeColor(String newColor, int newDuration) {
        this.color = newColor;
        this.duration = newDuration;
        System.out.println("Traffic light changed to " + color + " for " + duration + " seconds.");
    }

    // Method to check if the light is red
    public boolean isRed() {
        return color.equalsIgnoreCase("red");
    }

    // Method to check if the light is green
    public boolean isGreen() {
        return color.equalsIgnoreCase("green");
    }

    // Method to display current state
    public void printStatus() {
        System.out.println("Current color: " + color + ", Duration: " + duration + " seconds.");
    }

    public static void main(String[] args) {
        TrafficLight light = new TrafficLight("red", 30);
        light.printStatus();

        if (light.isRed()) {
            System.out.println("The light is RED. Stop!");
        }

        light.changeColor("green", 45);
        if (light.isGreen()) {
            System.out.println("The light is GREEN. Go!");
        }

        light.printStatus();
    }
}