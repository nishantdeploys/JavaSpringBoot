package com.example.ioc;

public class SmsNotification extends Notification{
    @Override
    public void sendNotification(){
        System.out.println("SMS Notification sent");
    }

}
