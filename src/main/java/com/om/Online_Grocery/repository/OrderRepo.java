package com.om.Online_Grocery.repository;

import com.om.Online_Grocery.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order,String> {
}
