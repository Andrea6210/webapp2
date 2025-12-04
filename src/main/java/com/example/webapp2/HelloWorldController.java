package com.example.webapp2;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2")
public class HelloWorldController {

    @RequestMapping(method = RequestMethod.GET, path = "/HelloWorld")
    public String helloWorld() {

        return "Hello World";
    }

    @GetMapping(path = "/ciao/{provincia}")
    public User ciao(
                      @PathVariable String provincia,
                      @RequestParam(value = "nome", required = true) String nome) {
        String saluto = String.format("Ciao %s, com'è il tempo in %s?", nome, provincia);
        return new User(nome, provincia, saluto);
    }
}


