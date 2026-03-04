package HotelBookingApplication;

import java.util.ArrayList;

public class HotelReservations {
    private int capacity;
    private ArrayList<Reservation> bookings;

    public HotelReservations(int capacity) {
        this.capacity = capacity;
        this.bookings = new ArrayList<>();
    }

    public void book(String guest, String roomType, int nights) {
        if (bookings.size() >= capacity) {
            System.out.println("No rooms available");
            return;
        }
        bookings.add(new Reservation(guest, roomType, nights));
        System.out.println("Booked for " + guest);
    }

    public void cancel(String guest) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).guest.equalsIgnoreCase(guest)) {
                bookings.remove(i);
                System.out.println("Cancelled for " + guest);
                return;
            }
        }
        System.out.println("Reservation not found");
    }

    public void findByType(String roomType) {
        ArrayList<Reservation> result = new ArrayList<>();
        for (Reservation r : bookings) if (r.roomType.equalsIgnoreCase(roomType)) result.add(r);
        System.out.println("Reservations for " + roomType + ": " + result);
    }

    public void showAll() {
        System.out.println("All bookings (" + bookings.size() + "/" + capacity + "): " + bookings);
    }

    public static void main(String[] args) {
        HotelReservations h = new HotelReservations(3);
        h.book("Amit", "Deluxe", 2);
        h.book("Priya", "Suite", 1);
        h.book("Riya", "Deluxe", 3);
        h.book("Karan", "Standard", 1);
        h.findByType("Deluxe");
        h.cancel("Priya");
        h.showAll();
    }
}

