package com.redis.redis.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Cacheable(value = "users" , key = "#id")
    public String getUser(String id){
        this.simulateSlowService();
        return "User is created" + id;
    }


    private void simulateSlowService(){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
