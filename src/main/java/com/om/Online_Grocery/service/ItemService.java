package com.om.Online_Grocery.service;

import com.om.Online_Grocery.entity.Item;
import com.om.Online_Grocery.exception.ResourceNotFoundException;
import com.om.Online_Grocery.repository.ItemRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemService {

    private final ItemRepo itemRepo;

    public ItemService(ItemRepo itemRepo) {
        this.itemRepo = itemRepo;
    }


    public Item createItem(Item item) {
        return itemRepo.save(item);
    }


    public Item getItemById(String id) {
        return itemRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
    }


    public List<Item> getAllItems() {
        return itemRepo.findAll();
    }


    public Item updateItem(String id, Item updatedItem) {

        Item item = itemRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));

        item.setName(updatedItem.getName());
        item.setCategory(updatedItem.getCategory());
        item.setPrice(updatedItem.getPrice());
        item.setQuantity(updatedItem.getQuantity());

        return itemRepo.save(item);
    }


    public void deleteItem(String id) {
        if(itemRepo.existsById(id))
        itemRepo.deleteById(id);
        else
            throw new ResourceNotFoundException("Item not found");
    }
}
