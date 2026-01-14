import java.time.LocalDate;

public class Reservation {
    private int reservationId;
    private String guestName;
    private String guestEmail;
    private int roomNumber;
    private RoomType roomType;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int numberOfNights;
    private double totalAmount;
    private boolean isPaid;
    private boolean isCancelled;
    
    public Reservation(int reservationId, String guestName, String guestEmail, 
                      int roomNumber, RoomType roomType, LocalDate checkIn, 
                      LocalDate checkOut) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.guestEmail = guestEmail;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.numberOfNights = (int) java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
        this.totalAmount = numberOfNights * roomType.getPricePerNight();
        this.isPaid = false;
        this.isCancelled = false;
    }
    
    public int getReservationId() {
        return reservationId;
    }
    
    public String getGuestName() {
        return guestName;
    }
    
    public String getGuestEmail() {
        return guestEmail;
    }
    
    public int getRoomNumber() {
        return roomNumber;
    }
    
    public RoomType getRoomType() {
        return roomType;
    }
    
    public LocalDate getCheckIn() {
        return checkIn;
    }
    
    public LocalDate getCheckOut() {
        return checkOut;
    }
    
    public int getNumberOfNights() {
        return numberOfNights;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public boolean isPaid() {
        return isPaid;
    }
    
    public void setPaid(boolean paid) {
        this.isPaid = paid;
    }
    
    public boolean isCancelled() {
        return isCancelled;
    }
    
    public void setCancelled(boolean cancelled) {
        this.isCancelled = cancelled;
    }
    
    @Override
    public String toString() {
        return String.format("Reservation ID: %d | Guest: %s | Room: %d (%s) | %s to %s | Amount: $%.2f | Status: %s",
            reservationId, guestName, roomNumber, roomType.getName(), 
            checkIn, checkOut, totalAmount, 
            isCancelled ? "Cancelled" : (isPaid ? "Paid" : "Pending Payment"));
    }
}
