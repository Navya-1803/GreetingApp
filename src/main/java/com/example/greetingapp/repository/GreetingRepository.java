package com.example.greetingapp.repository;

import com.example.greetingapp.model.Greeting;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class GreetingRepository {

    private final List<Greeting> greetings = new ArrayList<>();
    private int idCounter = 1;

    public Greeting save(Greeting greeting) {
        greeting.setId(idCounter++);
        greetings.add(greeting);
        return greeting;
    }

    public Optional<Greeting> findById(Integer id) {
        return greetings.stream()
                .filter(g -> g.getId().equals(id))
                .findFirst();
    }

    public List<Greeting> findAllGreetings() {
        return greetings;
    }

    public void deleteById(Integer id) {
        Optional<Greeting> greeting = findById(id);
        if (greeting.isPresent()) {
            greetings.remove(greeting.get());
        }
    }

}
