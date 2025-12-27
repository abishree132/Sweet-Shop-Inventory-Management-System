package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Warehouse {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int warehouseId;
 private String name;
 private String location;
 private String stockEntries;
 private String movements;
 public Warehouse(int warehouseId, String name, String location, String stockEntries) {
  this.warehouseId = warehouseId;
  this.name = name;
  this.location = location;
  this.stockEntries = stockEntries;
 }
 public Warehouse() {
 }
 public int getWarehouseId() {
  return warehouseId;
 }
 public void setWarehouseId(int warehouseId) {
  this.warehouseId = warehouseId;
 }
 public String getName() {
  return name;
 }
 public void setName(String name) {
  this.name = name;
 }
 public String getLocation() {
  return location;
 }
 public void setLocation(String location) {
  this.location = location;
 }
 public String getStockEntries() {
  return stockEntries;
 }
 public void setStockEntries(String stockEntries) {
  this.stockEntries = stockEntries;
 }
 public String getMovements() {
  return movements;
 }
 public void setMovements(String movements) {
  this.movements = movements;
 }
 
 
 
}

