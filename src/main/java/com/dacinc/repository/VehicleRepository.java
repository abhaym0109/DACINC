package com.dacinc.repository;

import com.dacinc.entity.Vehicle;
import com.dacinc.entity.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByDealerId(Long dealerId);
    
    @Query("SELECT v FROM Vehicle v WHERE v.dealer.subscriptionType = :subscriptionType")
    List<Vehicle> findByDealerSubscriptionType(@Param("subscriptionType") SubscriptionType subscriptionType);
}

