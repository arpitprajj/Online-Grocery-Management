package com.om.Online_Grocery.repository;

import com.om.Online_Grocery.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepo extends JpaRepository<Item,String> {
}
