package com.example.ioc;
import java.util.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IocApplication {

    public static void main(String[] args) {
        Notification notification = new Notification();
        OrderService orderService = new OrderService(notification);
        orderService.placeOrder();

    }

}
