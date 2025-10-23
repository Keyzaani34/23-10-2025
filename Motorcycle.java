public class Motorcycle extends Vehicle3 {
    private int engineCapacity;
    private String type;

    // Constructor
    public Motorcycle(String brand, int year, int engineCapacity, String type) {
        super(brand, year);  // Panggil constructor kelas induk Vehicle3
        this.engineCapacity = engineCapacity;
        this.type = type;
    }

    // Getter untuk engineCapacity
    public int getEngineCapacity() {
        return engineCapacity;
    }

    // Setter untuk engineCapacity
    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    // Getter untuk type
    public String getType() {
        return type;
    }

    // Setter untuk type
    public void setType(String type) {
        this.type = type;
    }

    // Override method displayInfo
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Engine Capacity: " + engineCapacity + " cc");
        System.out.println("Type: " + type);
    }
}