package com.email.service.Repo;

import com.email.service.Entitys.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BusRepository extends JpaRepository<Bus,Long> {
    List<Bus> findByFromLocationAndToLocationAndTravelDate(String fromLocation,
                                                           String toLocation,
                                                           LocalDate travelDate);
}
