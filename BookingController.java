package com.legacy.hotelserver.controllers;
import com.fasterxml.jackson.core.type.TypeReference;
import com.legacy.hotelserver.models.Booking;
import com.legacy.hotelserver.services.JsonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private static final Logger log = LoggerFactory.getLogger(BookingController.class);

    private final JsonService jsonService = new JsonService();
    private final String FILE = "src/main/resources/data/bookings.json";

    @GetMapping
    public List<Booking> getAll() {
        List<Booking> list = jsonService.readList(FILE, new TypeReference<List<Booking>>() {});
        log.info("Отправлен список всех бронирований: {}", list);
        return list;
    }

    @PostMapping
    public String create(@RequestBody Booking booking) {

        List<Booking> list = getAll();

        // Генерация id
        int newId = list.isEmpty() ? 1 : list.get(list.size() - 1).getId() + 1;
        booking.setId(newId);

        list.add(booking);
        jsonService.writeList(FILE, list);

        log.info("Бронирование создано: {}", booking);

        return "OK";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {

        List<Booking> list = getAll();

        boolean removed = list.removeIf(b -> b.getId() == id);

        jsonService.writeList(FILE, list);

        if (removed) {
            log.info("Бронирование с id={} удалено", id);
            return "DELETED";
        } else {
            log.warn("Бронирование с id={} не найдено", id);
            return "NOT_FOUND";
        }
    }
}
