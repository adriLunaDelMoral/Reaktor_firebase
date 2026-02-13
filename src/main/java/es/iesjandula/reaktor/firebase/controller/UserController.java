package es.iesjandula.reaktor.firebase.controller;

import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController
{
    @GetMapping("/me")
    public Map<String, Object> me(Authentication authentication)
    {
        return Map.of(
                "subject", authentication.getName(),
                "authorities", authentication.getAuthorities()
        );
    }
}
