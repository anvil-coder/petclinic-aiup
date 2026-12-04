package com.generated.anvilcoderpetclinicaiup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the application — created by the skeleton and deliberately in the ROOT package:
 * from here the component scan covers all modules. Do not add a second class
 * with @SpringBootApplication (two configurations break every @SpringBootTest).
 */
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
