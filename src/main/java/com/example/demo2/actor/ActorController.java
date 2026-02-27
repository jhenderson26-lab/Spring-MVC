package com.example.demo2.actor;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "api/v1/actor")
public class ActorController {

    private final ActorService actorService;

    @Autowired
    public ActorController(ActorService actorService){
        this.actorService = actorService;
    }
    @GetMapping
    public List<Actor> getActors(){
       return actorService.getActors();
    }

    @PostMapping
    public void registerNewActor(@RequestBody Actor actor){
        actorService.addNewActor(actor);
    }

    @GetMapping(path = "{actorId}")
    public Optional<Actor> getActor(@PathVariable("actorId") Long actorId){
        return actorService.findActor(actorId);
    }

    @DeleteMapping(path = "{actorId}")
    public void deleteActor(@PathVariable("actorId") Long actorId){
        actorService.deleteActor(actorId);
    }

    @PutMapping(path = "{actorId}")
    public void updateActor(
            @PathVariable("actorId") Long actorId,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String number,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) LocalDate dob
    ){
        actorService.updateActor(actorId, name, number, email, dob);
    }
}
