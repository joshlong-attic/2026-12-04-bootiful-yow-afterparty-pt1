package com.example.modulith.adoptions;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.annotation.Id;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
@Transactional
@Controller
@ResponseBody
class AdoptionsController {


    private final DogRepository dogRepository;
    private final ApplicationEventPublisher applicationEventPublisher;

    AdoptionsController(DogRepository dogRepository, ApplicationEventPublisher applicationEventPublisher) {
        this.dogRepository = dogRepository;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @PostMapping("/dogs/{dogId}/adoptions")
    void adopt(@PathVariable int dogId, @RequestParam String owner) {

        dogRepository.findById(dogId).ifPresent(dog -> {
            var updated = this.dogRepository.save(new Dog(dog.id(),
                    dog.name(), dog.description(), owner));
            IO.println("adopted " + updated);
            applicationEventPublisher.publishEvent(
                    new DogAdoptedEvent(updated.id()));
        });

    }
}

interface DogRepository extends ListCrudRepository<Dog, Integer> {
}

record Dog(@Id int id, String name, String description, String owner) {
}