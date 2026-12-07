public class Drone {

    private String model;
    private int maxRange;
    private int battery;
    private int speed;
    private int maxAltitude;

    public Drone(String model, int maxRange, int battery, int speed, int maxAltitude) {
        this.model = model;
        this.maxRange = maxRange;
        this.battery = battery;
        this.speed = speed;
        this.maxAltitude = maxAltitude;
    }

    public String getModel() {
        return model;
    }

    public int getMaxRange() {
        return maxRange;
    }

    public int getBattery() {
        return battery;
    }

    public int getSpeed() {
        return speed;
    }

    public int getMaxAltitude() {
        return maxAltitude;
    }

    @Override
    public String toString() {
        return "Model: " + model +
                "\nMenzil: " + maxRange + " km" +
                "\nBatarya: %" + battery +
                "\nHız: " + speed + " km/h" +
                "\nİrtifa: " + maxAltitude + " m";
    }
}