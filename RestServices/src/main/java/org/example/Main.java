package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@SpringBootApplication(scanBasePackages = {"org.example", "service", "domain", "repository","controller","util","notification","dto"})
public class Main {
    public static void main(String[] args) {

        SpringApplication.run(Main.class, args);
    }
}