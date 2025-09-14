package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Duration;

@RestController
public class Mycontroller {

    @GetMapping("/demo" )
    public Mono<String> greetingMessage() {
        return computeMessage()
                // combine two monos
              .zipWith(getNameFromDB())
              .map(value -> {
                  return value.getT1() + " " + value.getT2();
              });

    }

    private Mono<String> computeMessage() {
        return Mono.just("Hello, World!").delayElement(Duration.ofSeconds(5));
    }

    private Mono<String> getNameFromDB() {
        return Mono.just("Anji").delayElement(Duration.ofSeconds(5));
    }
}
