package org.godownManagement.serviceImpl;

import org.godownManagement.entities.Item;
import org.godownManagement.repository.ItemRepository;
import org.godownManagement.responseDtos.ItemResponse;
import org.godownManagement.service.ItemServiceInt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService implements ItemServiceInt {

    @Autowired
    ItemRepository itemRepository;

    @Override
    public List<ItemResponse> getAllItemsResponses() {
        List<Item> itemList= itemRepository.findAll();
        return convertToItemResponse (itemList);
    }

    List<ItemResponse> convertToItemResponse (List<Item> items) {
        List<ItemResponse> itemResponses= new ArrayList<>();
        for (Item item: items) {
            ItemResponse itemResponse= ItemResponse
                    .builder()
                    .itemId(item.getItemId())
                    .comodity(item.getComodity())
                    .type(item.getType())
                    .addressFrom(item.getAddressFrom())
                    .packing(item.getPacking())
                    .markaName(item.getMarkaName())
                    .build();
            itemResponses.add(itemResponse);
        }
        return itemResponses;
    }
}
