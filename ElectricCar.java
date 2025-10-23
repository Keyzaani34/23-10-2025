public class ElectricCar extends Car1 {
    private int batteryCapacity;
    private double chargingTime;

    // Constructor
    public ElectricCar(String brand, int year, String model, String fuelType,
                       int batteryCapacity, double chargingTime) {
        super(brand, year, model, fuelType);  // Panggil constructor kelas induk Car1
        this.batteryCapacity = batteryCapacity;
        this.chargingTime = chargingTime;
    }

    // Getter untuk batteryCapacity
    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    // Setter untuk batteryCapacity
    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    // Getter untuk chargingTime
    public double getChargingTime() {
        return chargingTime;
    }

    // Setter untuk chargingTime
    public void setChargingTime(double chargingTime) {
        this.chargingTime = chargingTime;
    }

    // Override method displayInfo
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Charging Time: " + chargingTime + " hours");
    }
}

class GacolineCar extends Car1 {
    private int tankCapacity;
    private double fuelEfficiency;

    // Constructor
    public GacolineCar(String brand, int year, String model, String fuelType,
                       int tankCapacity, double fuelEfficiency) {
        super(brand, year, model, fuelType);  // Panggil constructor kelas induk Car1
        this.tankCapacity = tankCapacity;
        this.fuelEfficiency = fuelEfficiency;
    }

    // Getter untuk tankCapacity
    public int getTankCapacity() {
        return tankCapacity;
    }

    // Setter untuk tankCapacity
    public void setTankCapacity(int tankCapacity) {
        this.tankCapacity = tankCapacity;
    }

    // Getter untuk fuelEfficiency
    public double getFuelEfficiency() {
        return fuelEfficiency;
    }

    // Setter untuk fuelEfficiency
    public void setFuelEfficiency(double fuelEfficiency) {
        this.fuelEfficiency = fuelEfficiency;
    }

    // Override method displayInfo
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Tank Capacity: " + tankCapacity + " L");
        System.out.println("Fuel Efficiency: " + fuelEfficiency + " km/L");
    }
}
