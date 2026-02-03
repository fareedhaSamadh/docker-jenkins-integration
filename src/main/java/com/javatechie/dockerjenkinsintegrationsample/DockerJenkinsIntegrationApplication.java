package com.javatechie.dockerjenkinsintegrationsample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DockerJenkinsIntegrationApplication {

    public static void main(String[] args) {
        SpringApplication.run(DockerJenkinsIntegrationApplication.class, args);
    }

        System.out.println("Inside my main method of spring boot application") ;
}
