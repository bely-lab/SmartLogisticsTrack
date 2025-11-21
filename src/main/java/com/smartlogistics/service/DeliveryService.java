package com.smartlogistics.service;

import com.smartlogistics.model.Delivery;
import com.smartlogistics.model.StatusUpdate;
import com.smartlogistics.exception.DataNotFoundException;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class DeliveryService {
    private static Map<Long, Delivery> deliveries = new HashMap<>();
    private static Map<Long, List<StatusUpdate>> statusByDelivery = new HashMap<>();
    private static AtomicLong deliveryIdCounter = new AtomicLong(200);
    private static AtomicLong statusIdCounter = new AtomicLong(2000);

    static {
        Delivery d1 = new Delivery();
        d1.setId(deliveryIdCounter.incrementAndGet());
        d1.setPickupAddress("Warehouse A");
        d1.setDropoffAddress("Shop 1");
        d1.setDriverId("driver1");
        d1.setStatus("pending");
        deliveries.put(d1.getId(), d1);
        statusByDelivery.put(d1.getId(), new ArrayList<>());
    }

    public List<Delivery> getAllDeliveries() { return new ArrayList<>(deliveries.values()); }

    public List<Delivery> getDeliveriesByStatus(String status) {
        List<Delivery> out = new ArrayList<>();
        for (Delivery d : deliveries.values()) if (status.equalsIgnoreCase(d.getStatus())) out.add(d);
        return out;
    }

    public List<Delivery> getDeliveriesPaginated(int start, int size) {
        List<Delivery> list = new ArrayList<>(deliveries.values());
        if (start < 0 || size <= 0 || start >= list.size()) return new ArrayList<>();
        int end = Math.min(start + size, list.size());
        return list.subList(start, end);
    }

    public Delivery getDelivery(long id) {
        Delivery d = deliveries.get(id);
        if (d == null) throw new DataNotFoundException("Delivery with id " + id + " not found");
        return d;
    }

    public Delivery addDelivery(Delivery d) {
        long id = deliveryIdCounter.incrementAndGet();
        d.setId(id);
        deliveries.put(id, d);
        statusByDelivery.put(id, new ArrayList<>());
        return d;
    }

    public Delivery updateDelivery(Delivery d) {
        if (d.getId() == 0 || !deliveries.containsKey(d.getId())) throw new DataNotFoundException("Delivery with id " + d.getId() + " not found");
        deliveries.put(d.getId(), d);
        return d;
    }

    public void removeDelivery(long id) {
        if (!deliveries.containsKey(id)) throw new DataNotFoundException("Delivery with id " + id + " not found");
        deliveries.remove(id);
        statusByDelivery.remove(id);
    }

    // Status updates
    public List<StatusUpdate> getStatusForDelivery(long deliveryId) {
        if (!deliveries.containsKey(deliveryId)) throw new DataNotFoundException("Delivery with id " + deliveryId + " not found");
        return statusByDelivery.getOrDefault(deliveryId, new ArrayList<>());
    }

    public StatusUpdate addStatus(long deliveryId, StatusUpdate s) {
        if (!deliveries.containsKey(deliveryId)) throw new DataNotFoundException("Delivery with id " + deliveryId + " not found");
        long id = statusIdCounter.incrementAndGet();
        s.setId(id);
        statusByDelivery.get(deliveryId).add(s);
        // optionally update the delivery's current status
        Delivery d = deliveries.get(deliveryId);
        d.setStatus(s.getStatus());
        deliveries.put(deliveryId, d);
        return s;
    }
}
