package com.example.places_to_visit.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class PlacesService {

    private final List<String> cities = Arrays.asList(
            "Bombay", "Pune", "Aurangabad", "Nagpur"
    );

    private final Map<String, List<String>> placesToVisit = new HashMap<>();

    public PlacesService() {
        placesToVisit.put("Bombay", Arrays.asList("Gateway of India", "Marine Drive", "Juhu Beach"));
        placesToVisit.put("Pune", Arrays.asList("Shaniwar Wada", "Aga Khan Palace"));
        placesToVisit.put("Aurangabad", Arrays.asList("Ajanta Caves", "Ellora Caves"));
        placesToVisit.put("Nagpur", Arrays.asList("Deekshabhoomi", "Ambazari Lake"));
    }

    public List<String> getCities() {
        return cities;
    }

    public List<String> getPlacesByCity(String city) {
        return placesToVisit.getOrDefault(city, Collections.emptyList());
    }
}

