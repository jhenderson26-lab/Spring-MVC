package com.example.demo2.actor;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ActorService {

    private final ActorRepository actorRepository;

    @Autowired
    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }


    public List<Actor> getActors() {
        return actorRepository.findAll();
    }

    public void addNewActor(Actor actor) {
        Optional<Actor> actorByEmail = actorRepository
                .findActorByEmail(actor.getEmail());
        if (actorByEmail.isPresent()) {
            throw new IllegalStateException("email taken");
        }
        actorRepository.save(actor);
    }

    public void deleteActor(Long actorId) {
        boolean exists = actorRepository.existsById(actorId);
        if (!exists) {
            throw new IllegalStateException("Actor with id " + actorId + " does not exists");
        }
        actorRepository.deleteById(actorId);
    }

    public Optional<Actor> findActor(Long actorId) {

        boolean exists = actorRepository.existsById(actorId);
        if (!exists) {
            throw new IllegalStateException("Their is no actor with the Id of " + actorId);
        }
        return actorRepository.findActorById(actorId);


    }

    @Transactional
    public void updateActor(Long actorId, String name, String number, String email, LocalDate dob) {
        Actor actor = actorRepository.findById(actorId).orElseThrow(() -> new IllegalStateException("Their is no actor with the id " + actorId));
        int currentYear = LocalDate.now().getYear();

        if (name != null && name.length() > 0 && !Objects.equals(actor.getName(), name)) {
            actor.setName(name);
        }
        if (number != null && number.length() > 0 && !Objects.equals(actor.getNumber(), number)) {
            actor.setNumber(number);
        }
        if (email != null && email.length() > 0 && !Objects.equals(actor.getEmail(), email)) {
            actor.setEmail(email);
        }
        if (dob != null && dob.getYear() < currentYear && !Objects.equals(actor.getDob(), dob)) {
            actor.setDob(dob);
        }
    }
}
