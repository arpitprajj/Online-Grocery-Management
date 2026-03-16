package com.om.Online_Grocery.service;

import com.om.Online_Grocery.entity.Customer;
import com.om.Online_Grocery.entity.Item;
import com.om.Online_Grocery.entity.Order;
import com.om.Online_Grocery.exception.ResourceNotFoundException;
import com.om.Online_Grocery.repository.CustomerRepo;
import com.om.Online_Grocery.repository.ItemRepo;
import com.om.Online_Grocery.repository.OrderRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepo orderRepo;
    private final CustomerRepo customerRepository;
    private final ItemRepo itemRepo;

    public OrderService(OrderRepo orderRepo,
                        CustomerRepo customerRepository,
                        ItemRepo itemRepo) {
        this.orderRepo = orderRepo;
        this.customerRepository = customerRepository;
        this.itemRepo = itemRepo;
    }



    public Order createOrder(Order order) {

        Customer customer = customerRepository
                .findById(order.getCustomer().getId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        List<Item> items = order.getItems()
                .stream()
                .map(i -> itemRepo.findById(i.getId())
                        .orElseThrow(() -> new ResourceNotFoundException("Item not found")))
                .toList();

        order.setCustomer(customer);
        order.setItems(items);

        return orderRepo.save(order);
    }


    public Order getOrderById(String id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }


    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }


    public Order updateOrder(String id, Order updatedOrder) {

        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setOrderDate(updatedOrder.getOrderDate());
        order.setTotalPrice(updatedOrder.getTotalPrice());
        order.setCustomer(updatedOrder.getCustomer());
        order.setItems(updatedOrder.getItems());

        return orderRepo.save(order);
    }


    public void deleteOrder(String id) {
        if(orderRepo.existsById(id))
        orderRepo.deleteById(id);
        else
            throw new ResourceNotFoundException("Order not found");
    }
}
