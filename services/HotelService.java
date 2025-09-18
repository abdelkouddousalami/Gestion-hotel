package services;

import domain.Hotel;
import repositories.HotelRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class HotelService {
    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public Hotel createHotel(String name, String address, int availableRooms) {
        if (availableRooms <= 0) {
            throw new IllegalArgumentException("Number of rooms must be positive.");
        }
        String id = UUID.randomUUID().toString();
        double rating = 0.0;
        Hotel hotel = new Hotel(id, name, address, availableRooms, rating);
        hotelRepository.save(hotel);
        return hotel;
    }

    public void updateHotel(String id, String newName, String newAddress, int newRooms) {
        Optional<Hotel> opt = hotelRepository.findById(id);
        if (opt.isEmpty())
            throw new IllegalArgumentException("Hotel not found.");
        Hotel hotel = opt.get();
        hotel.setName(newName);
        hotel.setAddress(newAddress);
        hotel.setAvailableRooms(newRooms);
        hotelRepository.update(hotel);
    }

    public void deleteHotel(String id) {
        hotelRepository.delete(id);
    }

    public List<Hotel> listHotels() {
        return hotelRepository.findAll();
    }

    public List<Hotel> listAvailableHotels() {
        return hotelRepository.findAvailable();
    }
}
