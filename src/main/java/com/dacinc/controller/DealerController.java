package com.dacinc.controller;

import com.dacinc.dto.DealerDTO;
import com.dacinc.service.DealerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dealers")
@Tag(name = "Dealer Management", description = "APIs for managing dealers")
public class DealerController {
    
    @Autowired
    private DealerService dealerService;
    
    @GetMapping
    @Operation(summary = "Get all dealers", description = "Retrieve a list of all dealers")
    public ResponseEntity<List<DealerDTO>> getAllDealers() {
        List<DealerDTO> dealers = dealerService.getAllDealers();
        return ResponseEntity.ok(dealers);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get dealer by ID", description = "Retrieve a specific dealer by their ID")
    public ResponseEntity<DealerDTO> getDealerById(@PathVariable Long id) {
        DealerDTO dealer = dealerService.getDealerById(id);
        return ResponseEntity.ok(dealer);
    }
    
    @PostMapping
    @Operation(summary = "Create a new dealer", description = "Create a new dealer with the provided information")
    public ResponseEntity<DealerDTO> createDealer(@Valid @RequestBody DealerDTO dealerDTO) {
        DealerDTO createdDealer = dealerService.createDealer(dealerDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDealer);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update dealer", description = "Update an existing dealer's information")
    public ResponseEntity<DealerDTO> updateDealer(@PathVariable Long id, @Valid @RequestBody DealerDTO dealerDTO) {
        DealerDTO updatedDealer = dealerService.updateDealer(id, dealerDTO);
        return ResponseEntity.ok(updatedDealer);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete dealer", description = "Delete a dealer by their ID")
    public ResponseEntity<Void> deleteDealer(@PathVariable Long id) {
        dealerService.deleteDealer(id);
        return ResponseEntity.noContent().build();
    }
}

