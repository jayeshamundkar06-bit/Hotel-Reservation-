import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String ROOMS_FILE = "rooms.txt";
    private static final String RESERVATIONS_FILE = "reservations.txt";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    
    // Save rooms to file
    public static void saveRooms(List<Room> rooms) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ROOMS_FILE))) {
            for (Room room : rooms) {
                writer.println(room.getRoomNumber() + "," + 
                              room.getType().name() + "," + 
                              room.isAvailable());
            }
        } catch (IOException e) {
            System.err.println("Error saving rooms: " + e.getMessage());
        }
    }
    
    // Load rooms from file
    public static List<Room> loadRooms() {
        List<Room> rooms = new ArrayList<>();
        File file = new File(ROOMS_FILE);
        
        if (!file.exists()) {
            // Create default rooms if file doesn't exist
            return createDefaultRooms();
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(ROOMS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int roomNumber = Integer.parseInt(parts[0]);
                    RoomType type = RoomType.valueOf(parts[1]);
                    boolean available = Boolean.parseBoolean(parts[2]);
                    Room room = new Room(roomNumber, type);
                    room.setAvailable(available);
                    rooms.add(room);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading rooms: " + e.getMessage());
            return createDefaultRooms();
        }
        
        return rooms.isEmpty() ? createDefaultRooms() : rooms;
    }
    
    // Create default rooms
    private static List<Room> createDefaultRooms() {
        List<Room> rooms = new ArrayList<>();
        int roomNum = 101;
        
        // Standard rooms (101-110)
        for (int i = 0; i < 10; i++) {
            rooms.add(new Room(roomNum++, RoomType.STANDARD));
        }
        
        // Deluxe rooms (111-115)
        for (int i = 0; i < 5; i++) {
            rooms.add(new Room(roomNum++, RoomType.DELUXE));
        }
        
        // Suite rooms (116-118)
        for (int i = 0; i < 3; i++) {
            rooms.add(new Room(roomNum++, RoomType.SUITE));
        }
        
        return rooms;
    }
    
    // Save reservations to file
    public static void saveReservations(List<Reservation> reservations) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(RESERVATIONS_FILE))) {
            for (Reservation res : reservations) {
                writer.println(res.getReservationId() + "," +
                              res.getGuestName() + "," +
                              res.getGuestEmail() + "," +
                              res.getRoomNumber() + "," +
                              res.getRoomType().name() + "," +
                              res.getCheckIn().format(DATE_FORMATTER) + "," +
                              res.getCheckOut().format(DATE_FORMATTER) + "," +
                              res.isPaid() + "," +
                              res.isCancelled());
            }
        } catch (IOException e) {
            System.err.println("Error saving reservations: " + e.getMessage());
        }
    }
    
    // Load reservations from file
    public static List<Reservation> loadReservations() {
        List<Reservation> reservations = new ArrayList<>();
        File file = new File(RESERVATIONS_FILE);
        
        if (!file.exists()) {
            return reservations;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(RESERVATIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 9) {
                    int reservationId = Integer.parseInt(parts[0]);
                    String guestName = parts[1];
                    String guestEmail = parts[2];
                    int roomNumber = Integer.parseInt(parts[3]);
                    RoomType roomType = RoomType.valueOf(parts[4]);
                    LocalDate checkIn = LocalDate.parse(parts[5], DATE_FORMATTER);
                    LocalDate checkOut = LocalDate.parse(parts[6], DATE_FORMATTER);
                    boolean isPaid = Boolean.parseBoolean(parts[7]);
                    boolean isCancelled = Boolean.parseBoolean(parts[8]);
                    
                    Reservation res = new Reservation(reservationId, guestName, guestEmail,
                                                     roomNumber, roomType, checkIn, checkOut);
                    res.setPaid(isPaid);
                    res.setCancelled(isCancelled);
                    reservations.add(res);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading reservations: " + e.getMessage());
        }
        
        return reservations;
    }
}
