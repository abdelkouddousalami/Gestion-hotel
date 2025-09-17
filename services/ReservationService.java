package services;

import domain.Hotel;
import domain.Reservation;
import repositories.HotelRepository;
import repositories.ReservationRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final HotelRepository hotelRepository;

    public ReservationService(ReservationRepository reservationRepository, HotelRepository hotelRepository) {
        this.reservationRepository = reservationRepository;
        this.hotelRepository = hotelRepository;
    }

    public Reservation reserveRoom(String hotelId, UUID clientId, int nights) {
        Optional<Hotel> optHotel = hotelRepository.findById(hotelId);
        if (optHotel.isEmpty())
            throw new IllegalArgumentException("Hotel not found.");
        Hotel hotel = optHotel.get();

        if (hotel.getAvailableRooms() <= 0) {
            throw new IllegalStateException("No available rooms.");
        }

        Reservation reservation = new Reservation(hotelId, clientId, nights);
        reservationRepository.save(reservation);

        hotel.setAvailableRooms(hotel.getAvailableRooms() - 1);
        hotelRepository.update(hotel);

        return reservation;
    }

    public void cancelReservation(UUID reservationId, UUID clientId) {
        Optional<Reservation> optRes = reservationRepository.findById(reservationId);
        if (optRes.isEmpty())
            throw new IllegalArgumentException("Reservation not found.");
        Reservation res = optRes.get();

        if (!res.getClientId().equals(clientId)) {
            throw new IllegalStateException("You can only cancel your own reservations.");
        }

        hotelRepository.findById(res.getHotelId()).ifPresent(hotel -> {
            hotel.setAvailableRooms(hotel.getAvailableRooms() + 1);
            hotelRepository.update(hotel);
        });

        reservationRepository.delete(reservationId);
    }

    public List<Reservation> getReservationHistory(UUID clientId) {
        return reservationRepository.findByClientId(clientId);
    }
}
