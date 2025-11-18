package com.tns.placementservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tns.placementservice.entity.Placement;

public interface PlacementRepository extends JpaRepository<Placement, Integer> {
}
