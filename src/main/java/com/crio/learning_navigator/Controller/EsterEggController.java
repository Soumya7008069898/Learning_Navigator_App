package com.crio.learning_navigator.Controller;

import java.util.HashMap;
import java.util.Map;
import com.crio.learning_navigator.Service.EasterEggService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/easter-egg")
public class EsterEggController {
    
    @Autowired
    private EasterEggService easterEggService;

    //controller method for easteregg feature
    @GetMapping("/hidden-feature/{number}")
    public ResponseEntity<Map<String,String>> getNumberFact(@PathVariable int number){
        String fact=easterEggService.getNumberFact(number);

        Map<String,String> response=new HashMap<>();
        response.put("message", "Great! You have found the hidden number fact ");
        response.put("response", fact);

        return ResponseEntity.ok(response);
    }
}
