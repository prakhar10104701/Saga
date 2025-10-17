package com.saga.practice.order.service.controller;

import com.saga.practice.order.service.dto.CustomerOrder;
import com.saga.practice.order.service.dto.OrderEvent;
import com.saga.practice.order.service.repository.OrderRepository;
import entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private KafkaTemplate<String,OrderEvent> kafkaTemplate;
    @PostMapping("/orders")
    public void createorder(@RequestBody CustomerOrder customerOrder){
        Order order = new Order();
        order.setAmount(customerOrder.getAmount());
        order.setItem(customerOrder.getItem());
        order.setQuantity(customerOrder.getQuantity());
        order.setStatus("CREATED");
        try{
            order = orderRepository.save(order);
            customerOrder.setOrderId(order.getId());
            OrderEvent orderEvent = new OrderEvent();
            orderEvent.setCustomerOrder(customerOrder);
            orderEvent.setType("ORDER_CREATED");
            kafkaTemplate.send("new-order", orderEvent);
        }catch(Exception e){
            order.setStatus("FAILED");
            orderRepository.save(order);
        }
    }

}
