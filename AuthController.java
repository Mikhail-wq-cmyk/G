package com.legacy.hotelserver.controllers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.legacy.hotelserver.services.JsonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JsonService jsonService = new JsonService();
    private final String USERS_FILE = "src/main/resources/data/users.json";

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> data) {

        String login = data.get("login");
        String password = data.get("password");

        List<Map<String, String>> users = jsonService.readList(
                USERS_FILE,
                new TypeReference<List<Map<String, String>>>() {}
        );

        boolean ok = users.stream().anyMatch(u ->
                u.get("login").equals(login) &&
                        u.get("password").equals(password)
        );

        if (ok) {
            return "OK";
        } else {
            return "ERROR: wrong login or password";
        }
    }
}
