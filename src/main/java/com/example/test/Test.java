package com.example.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class Test {

    private Map<String, Integer> count = new HashMap<>();
    int limit =0;
    long startTime = System.currentTimeMillis();
    @GetMapping("/string/{clientId}")
    public String getString (@PathVariable String clientId){
        long time = System.currentTimeMillis();
        if(clientId.equals("A"))
        {
            limit = 5;
        }
        else if(clientId.equals("B"))
            limit = 10;

        if(time -startTime> 60000 ){
            count.clear();
            startTime = time;
        }

        int currentCount = count.getOrDefault(clientId,0);

       if (currentCount<= limit){
           count.put(clientId, currentCount+1);
            return "A simple api"; }
       else
           return "Limit Exceeded";
    }
}
