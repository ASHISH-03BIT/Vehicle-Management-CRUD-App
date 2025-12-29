package javaproject.eselab.service;

import javaproject.eselab.model.Model;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Service {

    private List<Model> vehicleList = new ArrayList<>();

    // Add vehicle
    public Model addVehicle(Model vehicle) {
        vehicleList.add(vehicle);
        return vehicle;
    }

    // Get all vehicles
    public List<Model> getAllVehicles() {
        return vehicleList;
    }

    // Update vehicle by ID
    public Model updateVehicle(int id, Model updatedVehicle) {
        for (Model vehicle : vehicleList) {
            if (vehicle.getId() == id) {
                vehicle.setVehicleNumber(updatedVehicle.getVehicleNumber());
                vehicle.setOwnerName(updatedVehicle.getOwnerName());
                return vehicle;
            }
        }
        return null;
    }

    // Delete vehicle by ID
    public void deleteVehicle(int id) {
        vehicleList.removeIf(vehicle -> vehicle.getId() == id);
    }
}
