package com.zepto.zepto_backend.controllers;

import com.zepto.zepto_backend.dtos.ConsumerRequestBody;
import com.zepto.zepto_backend.service.ConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/consumer")
public class ConsumerController {

    @Autowired
    ConsumerService consumerService;

    @PostMapping("/create-account")
    public String registerConsumer(@RequestBody ConsumerRequestBody consumerRequestBody){
        // We should call consumerService -> Consumer Service will create Consumer inside the consumer table.
        // And Location inside the location Table.
        consumerService.createConsumer(consumerRequestBody);
        return "Consumer Created Successfully";
    }
}
