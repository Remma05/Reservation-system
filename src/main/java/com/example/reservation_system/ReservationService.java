package com.example.reservation_system;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ReservationService {
    public Reservation getReservationByID(
            Long id
    ) {
        return new Reservation(
                id,
                100L,
                54L,
                LocalDate.now(),
                LocalDate.now().plusDays(5),
                ReservationStatus.APPROVED
        );
    }
}
