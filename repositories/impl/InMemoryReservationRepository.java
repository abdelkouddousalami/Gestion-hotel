package repositories.impl;

import domain.Reservation;
import repositories.ReservationRepository;
import java.util.*;

public class InMemoryReservationRepository implements ReservationRepository {
    private final Map<UUID, Reservation> reservations = new HashMap<>();

    @Override
    public void save(Reservation reservation) {
        reservations.put(reservation.getId(), reservation);
    }

    @Override
    public Optional<Reservation> findById(UUID id) {
        return Optional.ofNullable(reservations.get(id));
    }

    @Override
    public void delete(UUID id) {
        reservations.remove(id);
    }

    @Override
    public List<Reservation> findByClientId(UUID clientId) {
        return reservations.values().stream()
                .filter(r -> r.getClientId().equals(clientId))
                .sorted(Comparator.comparing(Reservation::getTimestamp))
                .toList();
                }
}
