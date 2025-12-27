package com.example.demo.service;

import com.example.demo.model.Warehouse;
import com.example.demo.repository.WarehouseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WarehouseService {

  @Autowired
  private WarehouseRepo warehouseRepo;

  public Warehouse addWarehouse(Warehouse warehouse) {
    return warehouseRepo.save(warehouse);
  }

  public List<Warehouse> getWarehouse() {
    return warehouseRepo.findAll();
  }

  public Warehouse getWarehouseById(int id) {
    return warehouseRepo.findById(id).orElse(null);
  }

  public Warehouse updateWarehouse(int id, Warehouse warehouse) {
    Warehouse existing = warehouseRepo.findById(id).orElse(null);
    if (existing != null) {
      existing.setName(warehouse.getName());
      existing.setLocation(warehouse.getLocation());
      return warehouseRepo.save(existing);
    }
    return null;
  }

  public List<Warehouse> getWarehouseByLocation(String location) {
    return warehouseRepo.findByLocation(location);
  }

  public List<Warehouse> getWarehouseByLocationAndName(String location, String name) {
    return warehouseRepo.findByLocationAndName(location, name);
  }
}

