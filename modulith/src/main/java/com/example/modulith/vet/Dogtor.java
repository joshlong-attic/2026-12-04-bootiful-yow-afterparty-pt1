package com.example.modulith.vet;

import com.example.modulith.adoptions.DogAdoptedEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Transactional
@Service
class Dogtor {

    @ApplicationModuleListener
    void checkup(DogAdoptedEvent dogId) throws Exception {

        Thread.sleep(5000);
        IO.println("checking up on " + dogId);
    }
}
