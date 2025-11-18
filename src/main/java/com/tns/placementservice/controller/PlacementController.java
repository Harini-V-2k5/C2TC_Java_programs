package com.tns.placementservice.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.tns.placementservice.entity.Placement;
import com.tns.placementservice.service.PlacementService;

@RestController
@RequestMapping("/placements")
public class PlacementController {
    @Autowired
    private PlacementService service;
    
    // to retrieve(GET)
    @GetMapping
    public List<Placement> getAll() {
        return service.getAllPlacements();
    }
    
    //retrieve by id(GET by id)
    @GetMapping("/{id}")
    public Placement getById(@PathVariable Integer id) {
        return service.get(id);
    }
    
    //to add(POST)
    @PostMapping
    public Placement add(@RequestBody Placement placement) {
        return service.addPlacement(placement);
    }
    
    //delete
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
    	service.delete(id);
    }
}
