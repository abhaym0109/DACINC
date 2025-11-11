package com.dacinc.controller;

import com.dacinc.dto.VehicleDTO;
import com.dacinc.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@Tag(name = "Vehicle Management", description = "APIs for managing vehicles")
public class VehicleController {
    
    @Autowired
    private VehicleService vehicleService;
    
    @GetMapping
    @Operation(summary = "Get all vehicles", description = "Retrieve a list of all vehicles")
    public ResponseEntity<List<VehicleDTO>> getAllVehicles() {
        List<VehicleDTO> vehicles = vehicleService.getAllVehicles();
        return ResponseEntity.ok(vehicles);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get vehicle by ID", description = "Retrieve a specific vehicle by its ID")
    public ResponseEntity<VehicleDTO> getVehicleById(@PathVariable Long id) {
        VehicleDTO vehicle = vehicleService.getVehicleById(id);
        return ResponseEntity.ok(vehicle);
    }
    
    @GetMapping("/dealer/{dealerId}")
    @Operation(summary = "Get vehicles by dealer ID", description = "Retrieve all vehicles belonging to a specific dealer")
    public ResponseEntity<List<VehicleDTO>> getVehiclesByDealerId(@PathVariable Long dealerId) {
        List<VehicleDTO> vehicles = vehicleService.getVehiclesByDealerId(dealerId);
        return ResponseEntity.ok(vehicles);
    }
    
    @GetMapping("/premium")
    @Operation(summary = "Get vehicles from premium dealers", description = "Retrieve all vehicles belonging to PREMIUM dealers only")
    public ResponseEntity<List<VehicleDTO>> getVehiclesByPremiumDealers() {
        List<VehicleDTO> vehicles = vehicleService.getVehiclesByPremiumDealers();
        return ResponseEntity.ok(vehicles);
    }
    
    @PostMapping
    @Operation(summary = "Create a new vehicle", description = "Create a new vehicle with the provided information")
    public ResponseEntity<VehicleDTO> createVehicle(@Valid @RequestBody VehicleDTO vehicleDTO) {
        VehicleDTO createdVehicle = vehicleService.createVehicle(vehicleDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdVehicle);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update vehicle", description = "Update an existing vehicle's information")
    public ResponseEntity<VehicleDTO> updateVehicle(@PathVariable Long id, @Valid @RequestBody VehicleDTO vehicleDTO) {
        VehicleDTO updatedVehicle = vehicleService.updateVehicle(id, vehicleDTO);
        return ResponseEntity.ok(updatedVehicle);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete vehicle", description = "Delete a vehicle by its ID")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }
}

