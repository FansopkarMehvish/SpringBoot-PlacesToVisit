package com.example.places_to_visit.controller;

import com.example.places_to_visit.service.PlacesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")  // allow Angular + React
@RequestMapping("/api")
public class PlacesController {

    private final PlacesService placesService;

    public PlacesController(PlacesService placesService) {
        this.placesService = placesService;
    }

    @GetMapping("/places")
    public List<String> getCities() {
        return placesService.getCities();
    }

    @GetMapping("/places/{city}")
    public List<String> getPlacesByCity(@PathVariable String city) {
        return placesService.getPlacesByCity(city);
    }
}
