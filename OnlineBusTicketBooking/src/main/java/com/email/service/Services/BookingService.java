package com.email.service.Services;

import com.email.service.Entitys.Booking;
import com.email.service.Entitys.Bus;
import com.email.service.Entitys.Passenger;
import com.email.service.Entitys.Seat;

import com.email.service.Repo.BookingRepository;
import com.email.service.Repo.PassengerRepository;
import com.email.service.Repo.SeatRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final PassengerRepository passengerRepository;
    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;

    public BookingService(BookingRepository bookingRepository,
                          PassengerRepository passengerRepository,
                          SeatRepository seatRepository) {
        this.bookingRepository = bookingRepository;
        this.passengerRepository = passengerRepository;
        this.seatRepository = seatRepository;
    }
    public Booking saveBooking(Long passengerId, Bus bus, List<String> seatNumbers,
                               List<String> passengerNames, List<Integer> passengerAges,
                               List<String> passengerGenders, double totalPrice) {
        Passenger accountHolder = passengerRepository.findById(passengerId)
                .orElseThrow(() -> new RuntimeException("Passenger not found!"));

        Booking booking = new Booking();
        booking.setPassenger(accountHolder);
        booking.setEmail(accountHolder.getEmail());
        booking.setBus(bus);
        booking.setTotalPrice(totalPrice);
        booking.setBookingDate(LocalDate.now());
        booking.setStatus("Confirmed");

        Booking savedBooking = bookingRepository.save(booking);
        bookingRepository.flush();

        System.out.println("Booking Saved: " + savedBooking.getId());

        List<Passenger> passengers = new ArrayList<>();
        for (int i = 0; i < seatNumbers.size(); i++) {
            String seatNum = seatNumbers.get(i);

            Seat seat = seatRepository.findByBusIdAndSeatNumber(bus.getId(), seatNum)
                    .orElseThrow(() -> new RuntimeException("Seat not found: " + seatNum));
            seat.setBooked(true);
            seat.setBooking(savedBooking);

            Passenger newPassenger = new Passenger();
            newPassenger.setName(i < passengerNames.size() ? passengerNames.get(i) : "Unknown");
            newPassenger.setAge(i < passengerAges.size() ? passengerAges.get(i) : 0);
            newPassenger.setGender(i < passengerGenders.size() ? passengerGenders.get(i) : "Not Specified");
            newPassenger.setSeatNumber(seatNum);
            newPassenger.setBooking(savedBooking);
            newPassenger.setBus(bus);
            newPassenger.setSeat(seat);

            passengers.add(newPassenger);
            seatRepository.save(seat);
        }

        passengerRepository.saveAll(passengers);

        savedBooking.setPassengers(passengers);
        Booking finalBooking = bookingRepository.save(savedBooking);

        System.out.println("Final Booking Saved: " + finalBooking.getId());
        Optional<Booking> bookingCheck = bookingRepository.findById(savedBooking.getId());
        if (bookingCheck.isPresent()) {
            System.out.println("Booking Successfully Stored in Database: " + bookingCheck.get().getId());
        } else {
            System.out.println("Booking NOT Found in Database!");
        }

        return finalBooking;
    }





    public Optional<Booking> findById(Long bookingId) {
        return bookingRepository.findById(bookingId);
    }
    @Transactional
    public Booking getBookingWithPassengers(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found for ID: " + bookingId));
    }
    public List<Booking> getBookingsByPassengerId(Long passengerId) {
        return bookingRepository.findByPassengerId(passengerId);
    }
    public List<Booking> findByPassengerId(Long passengerId) {
        return bookingRepository.findByPassengerId(passengerId);
    }


}
