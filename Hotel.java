import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Hotel {
    private List<Room> rooms;
    private List<Reservation> reservations;
    private int nextReservationId;
    
    public Hotel() {
        this.rooms = FileManager.loadRooms();
        this.reservations = FileManager.loadReservations();
        this.nextReservationId = reservations.stream()
            .mapToInt(Reservation::getReservationId)
            .max()
            .orElse(0) + 1;
        updateRoomAvailability();
    }
    
    // Update room availability based on current reservations
    private void updateRoomAvailability() {
        LocalDate today = LocalDate.now();
        
        for (Room room : rooms) {
            room.setAvailable(true);
        }
        
        for (Reservation res : reservations) {
            if (!res.isCancelled() && res.getCheckOut().isAfter(today)) {
                Room room = findRoomByNumber(res.getRoomNumber());
                if (room != null) {
                    room.setAvailable(false);
                }
            }
        }
    }
    
    // Search available rooms
    public List<Room> searchAvailableRooms(RoomType type, LocalDate checkIn, LocalDate checkOut) {
        List<Room> availableRooms = new ArrayList<>();
        
        for (Room room : rooms) {
            if (type == null || room.getType() == type) {
                if (isRoomAvailable(room.getRoomNumber(), checkIn, checkOut)) {
                    availableRooms.add(room);
                }
            }
        }
        
        return availableRooms;
    }
    
    // Check if room is available for given dates
    private boolean isRoomAvailable(int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        for (Reservation res : reservations) {
            if (res.getRoomNumber() == roomNumber && !res.isCancelled()) {
                // Check for date overlap
                if (!(checkOut.isBefore(res.getCheckIn()) || checkIn.isAfter(res.getCheckOut()))) {
                    return false;
                }
            }
        }
        return true;
    }
    
    // Make a reservation
    public Reservation makeReservation(String guestName, String guestEmail, 
                                      int roomNumber, RoomType roomType,
                                      LocalDate checkIn, LocalDate checkOut) {
        if (!isRoomAvailable(roomNumber, checkIn, checkOut)) {
            return null;
        }
        
        Reservation reservation = new Reservation(nextReservationId++, guestName, guestEmail,
                                                   roomNumber, roomType, checkIn, checkOut);
        reservations.add(reservation);
        saveData();
        return reservation;
    }
    
    // Cancel a reservation
    public boolean cancelReservation(int reservationId) {
        Reservation res = findReservationById(reservationId);
        if (res != null && !res.isCancelled()) {
            res.setCancelled(true);
            saveData();
            return true;
        }
        return false;
    }
    
    // Process payment
    public Payment processPayment(int reservationId, String paymentMethod) {
        Reservation res = findReservationById(reservationId);
        if (res != null && !res.isCancelled() && !res.isPaid()) {
            Payment payment = new Payment(reservationId, reservationId, res.getTotalAmount(), paymentMethod);
            if (payment.isSuccessful()) {
                res.setPaid(true);
                saveData();
            }
            return payment;
        }
        return null;
    }
    
    // Find reservation by ID
    public Reservation findReservationById(int reservationId) {
        return reservations.stream()
            .filter(r -> r.getReservationId() == reservationId)
            .findFirst()
            .orElse(null);
    }
    
    // Find room by number
    public Room findRoomByNumber(int roomNumber) {
        return rooms.stream()
            .filter(r -> r.getRoomNumber() == roomNumber)
            .findFirst()
            .orElse(null);
    }
    
    // Get all reservations
    public List<Reservation> getAllReservations() {
        return new ArrayList<>(reservations);
    }
    
    // Get all rooms
    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }
    
    // Save data to files
    private void saveData() {
        FileManager.saveRooms(rooms);
        FileManager.saveReservations(reservations);
        updateRoomAvailability();
    }
}
