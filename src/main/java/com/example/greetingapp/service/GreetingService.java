package com.example.greetingapp.service;

import com.example.greetingapp.model.Greeting;
import com.example.greetingapp.repository.GreetingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GreetingService {

    private final GreetingRepository greetingRepository;

    public  GreetingService(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    public String getGreeting(String firstName, String lastName) {

        if(firstName != null && lastName != null) {
            return "Hello " + firstName + " " + lastName;
        }

        if(firstName != null) {
            return "Hello " + firstName;
        }
        if(lastName != null) {
            return "Hello " + lastName;
        }
        else return "Hello World";
    }

    public Greeting saveGreeting(String message) {
        Greeting greeting = new Greeting(message);
        return greetingRepository.save(greeting);
    }

    public Greeting findGreetingById(Integer id) {
        return greetingRepository.findById(id)
                .orElse(null);
    }

    public List<Greeting> findAllGreetings() {
        return greetingRepository.findAllGreetings();
    }

    public Greeting updateGreeting(Integer id, String message) {
        Greeting greeting = findGreetingById(id);
        greeting.setMessage(message);
        return greeting;
    }

    public void deleteGreeting(Integer id) {
        greetingRepository.deleteById(id);
    }

}
