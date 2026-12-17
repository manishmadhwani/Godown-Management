package org.godownManagement.controller;

import org.godownManagement.entities.City;
import org.godownManagement.responseDtos.ItemResponse;
import org.godownManagement.service.ICityService;
import org.godownManagement.service.ItemServiceInt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ItemController {

    Logger logger = LoggerFactory.getLogger(CityController.class);

    @Autowired
    ItemServiceInt itemServiceInt;

    @GetMapping("/fetchAllItems")
    ResponseEntity<List<ItemResponse>> getAllItems() {
        List<ItemResponse> itemResponses = itemServiceInt.getAllItemsResponses();
        logger.info("[getAllItems] Fetched all items and sending to the ui: {}", itemResponses.size());
        return ResponseEntity.status(HttpStatus.OK).body(itemResponses);
    }
}
