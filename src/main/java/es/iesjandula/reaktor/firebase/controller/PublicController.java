package es.iesjandula.reaktor.firebase.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicController
{
    @GetMapping("/ping")
    public Map<String, String> ping()
    {
        return Map.of("status", "ok");
    }
}
