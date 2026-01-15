package com.zepto.zepto_backend.service;

import com.zepto.zepto_backend.models.Location;
import com.zepto.zepto_backend.repositries.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LocationService {

    @Autowired
    LocationRepository locationRepository;

    public Location saveLocation(Location location){
        return locationRepository.save(location);
    }
}
