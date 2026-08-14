package com.example.greetingapp.repository;

import com.example.greetingapp.model.Greeting;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class GreetingRepository {

    private final List<Greeting> greetings = new ArrayList<>();

    public Greeting save(Greeting greeting) {
        greetings.add(greeting);
        return greeting;
    }
}
