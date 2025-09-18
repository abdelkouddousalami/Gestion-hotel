package ui;

public class Menu {
    public static void showMainMenu() {
        System.out.println("\n==== HOTEL RESERVATION ====");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("0. Exit");
    }

    public static void showUserMenu(String email) {
        System.out.println("\n==== Logged in as " + email + " ====");
        System.out.println("1. List Hotels");
        System.out.println("2. Reserve Room");
        System.out.println("3. Cancel Reservation");
        System.out.println("4. Reservation History");
        System.out.println("5. Update Email");
        System.out.println("6. Change Password");
        System.out.println("7. Logout");
    }
    public static void showAdminMenu(String email){
        System.out.println("\n==== Logged in as " + email + " ====");
        System.out.println("1. add Hotels");
        System.out.println("2. Reserve Room");
        System.out.println("3. Cancel Reservation");
        System.out.println("4. Reservation History");
        System.out.println("5. Update Email");
        System.out.println("6. Change Password");
        System.out.println("7. Logout");
    }
}
