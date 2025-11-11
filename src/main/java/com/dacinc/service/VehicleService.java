package com.dacinc.service;

import com.dacinc.dto.VehicleDTO;
import com.dacinc.entity.Dealer;
import com.dacinc.entity.SubscriptionType;
import com.dacinc.entity.Vehicle;
import com.dacinc.entity.VehicleStatus;
import com.dacinc.repository.DealerRepository;
import com.dacinc.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class VehicleService {
    
    @Autowired
    private VehicleRepository vehicleRepository;
    
    @Autowired
    private DealerRepository dealerRepository;
    
    public List<VehicleDTO> getAllVehicles() {
        return vehicleRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public VehicleDTO getVehicleById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
        return convertToDTO(vehicle);
    }
    
    public List<VehicleDTO> getVehiclesByDealerId(Long dealerId) {
        return vehicleRepository.findByDealerId(dealerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<VehicleDTO> getVehiclesByPremiumDealers() {
        return vehicleRepository.findByDealerSubscriptionType(SubscriptionType.PREMIUM).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public VehicleDTO createVehicle(VehicleDTO vehicleDTO) {
        Dealer dealer = dealerRepository.findById(vehicleDTO.getDealerId())
                .orElseThrow(() -> new RuntimeException("Dealer not found with id: " + vehicleDTO.getDealerId()));
        
        Vehicle vehicle = convertToEntity(vehicleDTO, dealer);
        vehicle = vehicleRepository.save(vehicle);
        return convertToDTO(vehicle);
    }
    
    public VehicleDTO updateVehicle(Long id, VehicleDTO vehicleDTO) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
        
        Dealer dealer = dealerRepository.findById(vehicleDTO.getDealerId())
                .orElseThrow(() -> new RuntimeException("Dealer not found with id: " + vehicleDTO.getDealerId()));
        
        vehicle.setDealer(dealer);
        vehicle.setModel(vehicleDTO.getModel());
        vehicle.setPrice(vehicleDTO.getPrice());
        vehicle.setStatus(vehicleDTO.getStatus());
        
        vehicle = vehicleRepository.save(vehicle);
        return convertToDTO(vehicle);
    }
    
    public void deleteVehicle(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new RuntimeException("Vehicle not found with id: " + id);
        }
        vehicleRepository.deleteById(id);
    }
    
    private VehicleDTO convertToDTO(Vehicle vehicle) {
        return new VehicleDTO(
                vehicle.getId(),
                vehicle.getDealer().getId(),
                vehicle.getModel(),
                vehicle.getPrice(),
                vehicle.getStatus()
        );
    }
    
    private Vehicle convertToEntity(VehicleDTO vehicleDTO, Dealer dealer) {
        Vehicle vehicle = new Vehicle();
        vehicle.setDealer(dealer);
        vehicle.setModel(vehicleDTO.getModel());
        vehicle.setPrice(vehicleDTO.getPrice());
        vehicle.setStatus(vehicleDTO.getStatus() != null ? vehicleDTO.getStatus() : VehicleStatus.AVAILABLE);
        return vehicle;
    }
}

