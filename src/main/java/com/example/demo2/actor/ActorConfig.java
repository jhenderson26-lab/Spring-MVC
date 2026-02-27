package com.example.demo2.actor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import static java.time.Month.*;

@Configuration
public class ActorConfig {
    @Bean
    CommandLineRunner commandLineRunner(
            ActorRepository repository) {
        return args -> {
            Actor jack = new Actor(
                    "Jack Black",
                    "1 (305) 290-9732",
                    "JackBlack@gmail.com",
                    LocalDate.of(1969, AUGUST, 28)
            );

            Actor white = new Actor(
                    "Jack White",
                    "1 (754) 671-8420",
                    "JackWhite@gmail.com",
                    LocalDate.of(1975, JULY, 9)
            );
            repository.saveAll(
                    List.of(jack, white)
            );
        };
    }
}
