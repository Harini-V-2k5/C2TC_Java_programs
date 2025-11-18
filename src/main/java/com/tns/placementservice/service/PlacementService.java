package com.tns.placementservice.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tns.placementservice.entity.Placement;
import com.tns.placementservice.repository.PlacementRepository;

@Service
public class PlacementService {
    @Autowired
    private PlacementRepository repo;

    public List<Placement> getAllPlacements() {
        return repo.findAll();
    }
    
    public Placement get(Integer id){
    	return repo.findById(id).get();
    }
    public Placement addPlacement(Placement placement) {
        return repo.save(placement);
    }
    
    public void delete(Integer id) {
    	repo.deleteById(id);
    }
}
