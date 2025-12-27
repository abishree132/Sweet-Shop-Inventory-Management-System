package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Warehouse;
import com.example.demo.service.WarehouseService;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

  @Autowired
  private WarehouseService warehouseService;

  @PostMapping
  public ResponseEntity<Warehouse> addWarehouse(@RequestBody Warehouse w) {
    return new ResponseEntity<>(warehouseService.addWarehouse(w), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Warehouse>> getAll() {
    return ResponseEntity.ok(warehouseService.getWarehouse());
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> getById(@PathVariable int id) {
    Warehouse w = warehouseService.getWarehouseById(id);
    return w != null ? ResponseEntity.ok(w) : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
  }

  @PutMapping("/{id}")
  public ResponseEntity<?> update(@PathVariable int id, @RequestBody Warehouse warehouse) {
    Warehouse updated = warehouseService.updateWarehouse(id, warehouse);
    return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
  }

  @GetMapping("/location/{location}")
  public ResponseEntity<?> getByLocation(@PathVariable String location) {
    List<Warehouse> list = warehouseService.getWarehouseByLocation(location);
    return list.isEmpty() ? ResponseEntity.status(HttpStatus.NO_CONTENT)
        .body("No warehouses found at location: " + location) : ResponseEntity.ok(list);
  }

  @GetMapping("/location/{location}/name/{name}")
  public ResponseEntity<?> getByLocationAndName(@PathVariable String location, @PathVariable String name) {
    List<Warehouse> list = warehouseService.getWarehouseByLocationAndName(location, name);
    return list.isEmpty() ? ResponseEntity.status(HttpStatus.NO_CONTENT)
        .body("No warehouses found at location: " + location + " with name: " + name) : ResponseEntity.ok(list);
  }
}

