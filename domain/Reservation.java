package domain;

import java.time.Instant;
import java.util.UUID;

public class Reservation {
    private final UUID id;          
    private final Instant timestamp; 
    private final String hotelId; 
    private final UUID clientId;
    private int nights; 

    public Reservation(String hotelId, UUID clientId, int nights) {
        if (nights <= 0) {
            throw new IllegalArgumentException("Number of nights must be greater than 0");
        }
        this.id = UUID.randomUUID();
        this.timestamp = Instant.now();
        this.hotelId = hotelId;
        this.clientId = clientId;
        this.nights = nights;
    }


    public UUID getId() {
        return id;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getHotelId() {
        return hotelId;
    }

    public UUID getClientId() {
        return clientId;
    }

    public int getNights() {
        return nights;
    }


    public void setNights(int nights) {
        if (nights <= 0) {
            throw new IllegalArgumentException("Number of nights must be greater than 0");
        }
        this.nights = nights;
    }


    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", timestamp=" + timestamp +
                ", hotelId='" + hotelId + '\'' +
                ", clientId=" + clientId +
                ", nights=" + nights +
                '}';
    }
}
