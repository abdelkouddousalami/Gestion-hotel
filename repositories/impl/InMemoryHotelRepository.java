package repositories.impl;

import domain.Hotel;
import repositories.HotelRepository;
import java.util.*;

public class InMemoryHotelRepository implements HotelRepository {
    private final Map<String, Hotel> hotels = new HashMap<>();

    @Override
    public void save(Hotel hotel) {
        hotels.put(hotel.getHotelId(), hotel);
    }

    @Override
    public Optional<Hotel> findById(String id) {
        return Optional.ofNullable(hotels.get(id));
    }

    @Override
    public void update(Hotel hotel) {
        hotels.put(hotel.getHotelId(), hotel);
    }

    @Override
    public void delete(String id) {
        hotels.remove(id);
    }

    @Override
    public List<Hotel> findAll() {
        return new ArrayList<>(hotels.values());
    }

    @Override
    public List<Hotel> findAvailable() {
        return hotels.values().stream().filter(h -> h.getAvailableRooms() > 0).toList();
    }
}
