package javaproject.eselab.model;

public class Model {

    private int id;
    private String vehicleNumber;
    private String ownerName;

    // No-argument constructor
    public Model() {
    }

    // Parameterized constructor
    public Model(int id, String vehicleNumber, String ownerName) {
        this.id = id;
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
}
