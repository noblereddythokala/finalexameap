package com.nt.spring.finalex.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.nt.spring.finalex.Repository.ReservationRepository;
import com.nt.spring.finalex.model.Reservation;

@RestController
@RequestMapping("/api/reservations")
public class ReservationRestController {

    @Autowired
    private ReservationRepository repository;

    @PostMapping
    public Reservation save(@RequestBody Reservation reservation) {
        return repository.save(reservation);
    }

    @GetMapping
    public List<Reservation> getAll() {
        return repository.findAll();
    }

    @PutMapping("/{id}")
    public Reservation update(
            @PathVariable String id,
            @RequestBody Reservation reservation) {
        reservation.setId(id);
        return repository.save(reservation);
    }
}
