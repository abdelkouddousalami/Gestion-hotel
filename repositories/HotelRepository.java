package repositories;

import domain.Hotel;
import java.util.*;

public interface HotelRepository {
    void save(Hotel hotel);
    Optional<Hotel> findById(String id);
    void update(Hotel hotel);
    void delete(String id);
    List<Hotel> findAll();
    List<Hotel> findAvailable();
}
