package repositories;

import domain.Reservation;
import java.util.*;

public interface ReservationRepository {
    void save(Reservation reservation);
    Optional<Reservation> findById(UUID id);
    void delete(UUID id);
    List<Reservation> findByClientId(UUID clientId);
}
