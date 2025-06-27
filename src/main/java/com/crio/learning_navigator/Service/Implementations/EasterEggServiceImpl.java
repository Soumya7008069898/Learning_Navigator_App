package com.crio.learning_navigator.Service.Implementations;

import com.crio.learning_navigator.Service.EasterEggService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class EasterEggServiceImpl implements EasterEggService {

    //easter egg feature implementation
    @Override
    public String getNumberFact(int number) {
        // TODO Auto-generated method stub
        String url="http://numbersapi.com/" + number;
        RestTemplate restTemplate=new RestTemplate();
        try{
            return restTemplate.getForObject(url,String.class);
        }catch(Exception e){
            return "No facts for the current number is found";
        }
        
    }
    
}
