package com.saga.practice.order.service.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saga.practice.order.service.dto.OrderEvent;
import com.saga.practice.order.service.repository.OrderRepository;
import entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ReverseOrder {

    @Autowired
    private OrderRepository orderRepository;
    @KafkaListener(
            topics = "reverse-orders",
            groupId = "orders-group"
    )
    public void reverseOrder(String event){
        System.out.println("reverse order event "+event);

        try{
            OrderEvent orderEvent = new ObjectMapper().readValue(event,OrderEvent.class);
            Optional<Order> order  = orderRepository.findById(orderEvent.getCustomerOrder().getOrderId());
            order.ifPresent(o-> {
                o.setStatus("FAILED");
                orderRepository.save(o);
            });
        }catch(Exception e){
            System.out.println("Exception occured while reverting the order details");
        }
    }
}
