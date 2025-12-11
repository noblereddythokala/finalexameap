package com.nt.spring.finalex.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.nt.spring.finalex.Repository.ReservationRepository;
import com.nt.spring.finalex.model.Reservation;

@Controller
public class ReservationViewController {

    @Autowired
    private ReservationRepository repository;

    @GetMapping("/reservation")
    public String showForm() {
        return "reservation-form";
    }

    @PostMapping("/reservation/save")
    public String save(Reservation reservation) {
        repository.save(reservation);
        return "reservation-form";
    }
}
