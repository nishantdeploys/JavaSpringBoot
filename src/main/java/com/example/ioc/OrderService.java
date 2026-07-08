package com.example.ioc;
public class OrderService {
    Notification notification;

    OrderService(Notification notification) {
        this.notification = notification;
    }

    public void placeOrder(){
        System.out.println("Order Placed");
        notification.sendNotification();
    }

}