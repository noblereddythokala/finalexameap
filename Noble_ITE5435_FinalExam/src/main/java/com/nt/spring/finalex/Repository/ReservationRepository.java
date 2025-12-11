package com.nt.spring.finalex.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.nt.spring.finalex.model.Reservation;

public interface ReservationRepository
        extends MongoRepository<Reservation, String> {
}
