package kz.bitlab.gitExample.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StartController {

    @GetMapping("/first")
    public String first() {
        return "alsjbfsbdm";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }
}
