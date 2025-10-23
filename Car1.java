public class Car1 extends Vehicle3 {
    private String model;
    private String fuelType;

    // Constructor
    public Car1(String brand, int year, String model, String fuelType) {
        super(brand, year); // Memanggil constructor dari Vehicle3
        this.model = model;
        this.fuelType = fuelType;
    }

    // Getter untuk model
    public String getModel() {
        return model;
    }

    // Setter untuk model
    public void setModel(String model) {
        this.model = model;
    }

    // Getter untuk fuelType
    public String getFuelType() {
        return fuelType;
    }

    // Setter untuk fuelType
    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    // Override method displayInfo
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Model: " + model);
        System.out.println("Fuel Type: " + fuelType);
    }
}


