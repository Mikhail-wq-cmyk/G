package com.legacy.hotelserver.controllers;
import com.fasterxml.jackson.core.type.TypeReference;
import com.legacy.hotelserver.models.Room;
import com.legacy.hotelserver.services.JsonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomsController {

    private final JsonService jsonService = new JsonService();
    private final String ROOMS_FILE = "src/main/resources/data/rooms.json";

    @GetMapping
    public List<Room> getRooms() {
        return jsonService.readList(ROOMS_FILE, new TypeReference<List<Room>>() {});
    }

    @PostMapping
    public String addRoom(@RequestBody Room room) {
        List<Room> rooms = jsonService.readList(ROOMS_FILE, new TypeReference<List<Room>>() {});
        rooms.add(room);
        jsonService.writeList(ROOMS_FILE, rooms);
        return "Комната добавлена";
    }

    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable int id) {
        List<Room> rooms = jsonService.readList(ROOMS_FILE, new TypeReference<List<Room>>() {});
        rooms.removeIf(r -> r.getId() == id);
        jsonService.writeList(ROOMS_FILE, rooms);
        return "Комната удалена";
    }

    @PutMapping("/{id}")
    public String updateRoom(@PathVariable int id, @RequestBody Room updated) {
        List<Room> rooms = jsonService.readList(ROOMS_FILE, new TypeReference<List<Room>>() {});

        for (Room r : rooms) {
            if (r.getId() == id) {
                r.setName(updated.getName());
                r.setPricePerNight(updated.getPricePerNight());
            }
        }

        jsonService.writeList(ROOMS_FILE, rooms);
        return "Комната обновлена";
    }
}

