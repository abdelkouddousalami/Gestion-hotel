package ui;

import services.*;
import domain.*;

import java.util.UUID;

public class ConsoleUI {
    private final AuthService authService;
    private final HotelService hotelService;
    private final ReservationService reservationService;
    private final InputHandler input = new InputHandler();

    public ConsoleUI(AuthService authService, HotelService hotelService, ReservationService reservationService) {
        this.authService = authService;
        this.hotelService = hotelService;
        this.reservationService = reservationService;
    }

    public void start() {
        boolean running = true;
        while (running) {
            if (authService.getLoggedInClient() == null) {
                Menu.showMainMenu();
                int choice = input.getInt("Choose");
                switch (choice) {
                    case 1 -> handleRegister();
                    case 2 -> handleLogin();
                    case 0 -> running = false;
                }
            } else if (authService.getLoggedInClient().getRole().equals("admin")) {
                Menu.showAdminMenu(authService.getLoggedInClient().getEmail());
                int choice = input.getInt("Choose");
                switch (choice) {
                    case 1 -> creatHotel();
                    case 2 -> reserveRoom();
                    case 3 -> cancelReservation();
                    case 4 -> viewHistory();
                    case 5 -> updateEmail();
                    case 6 -> changePassword();
                    case 7 -> authService.logout();
                }
            } else {
                Menu.showUserMenu(authService.getLoggedInClient().getEmail());
                int choice = input.getInt("Choose");
                switch (choice) {
                    case 1 -> listHotels();
                    case 2 -> reserveRoom();
                    case 3 -> cancelReservation();
                    case 4 -> viewHistory();
                    case 5 -> updateEmail();
                    case 6 -> changePassword();
                    case 7 -> authService.logout();
                }
            }
        }
        System.out.println("Goodbye ");
    }

    private void handleRegister() {
        String name = input.getString("Full name");
        String email = input.getString("Email");
        String pwd = input.getString("Password");
        String role = "user";
        try {
            authService.register(role, name, email, pwd);
            System.out.println("Registration successful!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleLogin() {
        String email = input.getString("Email");
        String pwd = input.getString("Password");
        try {
            authService.login(email, pwd);
            System.out.println("Login successful!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void creatHotel() {
    System.out.println("=== Create a new Hotel ===");
    String name = input.getString("Hotel name");
    String address = input.getString("Address");
    int rooms = input.getInt("Number of available rooms");

    try {
        Hotel hotel = hotelService.createHotel(name, address, rooms);
        System.out.println("Hotel created successfully: " + hotel);
    } catch (Exception e) {
        System.out.println("Error while creating hotel: " + e.getMessage());
    }
}


    private void listHotels() {
        hotelService.listHotels().forEach(System.out::println);
    }

    private void reserveRoom() {
        String hotelId = input.getString("Hotel ID");
        int nights = input.getInt("Nights");
        try {
            Reservation res = reservationService.reserveRoom(hotelId, authService.getLoggedInClient().getId(), nights);
            System.out.println("Reservation successful: " + res);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void cancelReservation() {
        String idStr = input.getString("Reservation ID (UUID)");
        try {
            reservationService.cancelReservation(UUID.fromString(idStr), authService.getLoggedInClient().getId());
            System.out.println("Reservation cancelled.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewHistory() {
        reservationService.getReservationHistory(authService.getLoggedInClient().getId())
                .forEach(System.out::println);
    }

    private void updateEmail() {
        String newEmail = input.getString("New email");
        try {
            authService.updateEmail(newEmail);
            System.out.println("Email updated.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void changePassword() {
        String newPwd = input.getString("New password");
        try {
            authService.updatePassword(newPwd);
            System.out.println("Password updated.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
