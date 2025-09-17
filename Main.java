import repositories.impl.*;
import services.*;
import ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        InMemoryClientRepository clientRepo = new InMemoryClientRepository();
        InMemoryHotelRepository hotelRepo = new InMemoryHotelRepository();
        InMemoryReservationRepository reservationRepo = new InMemoryReservationRepository();

        AuthService authService = new AuthService(clientRepo);
        HotelService hotelService = new HotelService(hotelRepo);
        ReservationService reservationService = new ReservationService(reservationRepo, hotelRepo);

        ConsoleUI consoleUI = new ConsoleUI(authService, hotelService, reservationService);
        consoleUI.start();
    }
}
