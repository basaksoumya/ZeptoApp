package com.zepto.zepto_backend.service;

import com.zepto.zepto_backend.dtos.ConsumerRequestBody;
import com.zepto.zepto_backend.models.Location;
import com.zepto.zepto_backend.models.User;
import com.zepto.zepto_backend.repositries.UserRepository;
import com.zepto.zepto_backend.utility.MappingUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    @Autowired
    MappingUtility mappingUtility;

    @Autowired
    UserService userService;

    @Autowired
    LocationService locationService;

    public void createConsumer(ConsumerRequestBody consumerRequestBody){
        // From This consumerRequestBody we should consumer model object
        // And after creating consumer model object we will be saving it in user Table.
        // Utility Classes: These are the classes in which we write helper logics which can used across many services.
        // We want to map details from ConsumerRequestBody to consumer model
        // So, We need to write some mapping logic and that mapping logic we will keep in MappingUtility
        User consumer = mappingUtility.mapConsumerRBToUser(consumerRequestBody);
        // We need to save this consumer object inside the user table
        consumer = userService.saveUser(consumer);
        // After creating consumer we need to create location inside the location table

        Location location = mappingUtility.mapConsumerRBToLocation(consumerRequestBody, consumer);
        // I should call locationService to save location inside the locationTable
        locationService.saveLocation(location);
    }


}
