public class Vehicle3 {
    private String brand;
    private int year;

    // Constructor
    public Vehicle3(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Getter untuk brand
    public String getBrand() {
        return brand;
    }

    // Setter untuk brand
    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Getter untuk year
    public int getYear() {
        return year;
    }

    // Setter untuk year
    public void setYear(int year) {
        this.year = year;
    }

    // Method untuk menampilkan informasi kendaraan
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}
