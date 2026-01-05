package com.email.service.Repo;

import com.email.service.Entitys.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PassengerRepository extends JpaRepository<Passenger,Long> {
    Passenger findByEmailAndPassword(String email, String password);
    Optional<Passenger> findByEmail(String email);



}
