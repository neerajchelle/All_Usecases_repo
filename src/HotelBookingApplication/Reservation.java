package HotelBookingApplication;

class Reservation {
    String guest;
    String roomType;
    int nights;

    public Reservation(String guest, String roomType, int nights) {
        this.guest = guest;
        this.roomType = roomType;
        this.nights = nights;
    }

    public String toString() {
        return guest + " - " + roomType + " x" + nights;
    }
}
