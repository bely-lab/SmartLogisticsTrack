package com.smartlogistics.service;

import com.smartlogistics.model.Vehicle;
import com.smartlogistics.model.MaintenanceRecord;
import com.smartlogistics.exception.DataNotFoundException;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class VehicleService {
    private static Map<Long, Vehicle> vehicles = new HashMap<>();
    private static Map<Long, List<MaintenanceRecord>> maintenanceByVehicle = new HashMap<>();
    private static AtomicLong vehicleIdCounter = new AtomicLong(100);
    private static AtomicLong maintenanceIdCounter = new AtomicLong(1000);

    static {
        Vehicle v1 = new Vehicle(vehicleIdCounter.incrementAndGet(), "ABC-123", "truck", "active", 60.1708, 24.9375);
        Vehicle v2 = new Vehicle(vehicleIdCounter.incrementAndGet(), "XYZ-999", "van", "idle", 60.1921, 24.9458);
        vehicles.put(v1.getId(), v1);
        vehicles.put(v2.getId(), v2);
        maintenanceByVehicle.put(v1.getId(), new ArrayList<>());
        maintenanceByVehicle.put(v2.getId(), new ArrayList<>());
    }

    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles.values());
    }

    public List<Vehicle> getVehiclesByType(String type) {
        List<Vehicle> out = new ArrayList<>();
        for (Vehicle v : vehicles.values()) if (type.equalsIgnoreCase(v.getType())) out.add(v);
        return out;
    }

    public List<Vehicle> getVehiclesPaginated(int start, int size) {
        List<Vehicle> list = new ArrayList<>(vehicles.values());
        if (start < 0 || size <= 0 || start >= list.size()) return new ArrayList<>();
        int end = Math.min(start + size, list.size());
        return list.subList(start, end);
    }

    public Vehicle getVehicle(long id) {
        Vehicle v = vehicles.get(id);
        if (v == null) throw new DataNotFoundException("Vehicle with id " + id + " not found");
        return v;
    }

    public Vehicle addVehicle(Vehicle v) {
        long id = vehicleIdCounter.incrementAndGet();
        v.setId(id);
        vehicles.put(id, v);
        maintenanceByVehicle.put(id, new ArrayList<>());
        return v;
    }

    public Vehicle updateVehicle(Vehicle v) {
        if (v.getId() == 0 || !vehicles.containsKey(v.getId())) {
            throw new DataNotFoundException("Vehicle with id " + v.getId() + " not found");
        }
        vehicles.put(v.getId(), v);
        return v;
    }

    public void removeVehicle(long id) {
        if (!vehicles.containsKey(id)) throw new DataNotFoundException("Vehicle with id " + id + " not found");
        vehicles.remove(id);
        maintenanceByVehicle.remove(id);
    }

    // Maintenance
    public List<MaintenanceRecord> getMaintenanceForVehicle(long vehicleId) {
        if (!vehicles.containsKey(vehicleId)) throw new DataNotFoundException("Vehicle with id " + vehicleId + " not found");
        return maintenanceByVehicle.getOrDefault(vehicleId, new ArrayList<>());
    }

    public MaintenanceRecord addMaintenance(long vehicleId, MaintenanceRecord mr) {
        if (!vehicles.containsKey(vehicleId)) throw new DataNotFoundException("Vehicle with id " + vehicleId + " not found");
        long id = maintenanceIdCounter.incrementAndGet();
        mr.setId(id);
        maintenanceByVehicle.get(vehicleId).add(mr);
        return mr;
    }
}
