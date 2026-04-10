// File: Sensor.java — Parent class (Abstract)
public abstract class Sensor {
    // Atribut (field)
    protected String id;
    protected String location;
    protected String status;
    // Constructor
    public Sensor(String id, String location) {
        this.id = id;
        this.location = location;
        this.status = "INACTIVE";
    }

    // Method abstrak — HARUS diimplementasi oleh child class
    public abstract String getType();

    // Method biasa - bisa diwarisi langsung
    public void activate() {
        this.status = "ACTIVE";
        System.out.println(getType() + " " + id + " diaktifkan.");
    }

    // Getter (Encapsulation)
    public String getId() {return id;}
    public String getStatus() {return status;}
}