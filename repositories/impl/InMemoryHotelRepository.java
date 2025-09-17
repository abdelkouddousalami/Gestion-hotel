package repositories.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import domain.Hotel;
import repositories.HotelRepository;


public class InMemoryHotelRepository implements HotelRepository{
    Map<UUID, Hotel> hotels = new HashMap<>();
    @Override
    public void addHotel(Hotel hotel) {
        
      hotels.put(hotel.getIdenttifier(), hotel);

    }

    

    
}
