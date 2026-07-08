package com.example.ioc;

public class EmailNotification extends Notification {
    
    @Override
    public void sendNotification(){
        System.out.println("Email Notification sent");
    }

}
