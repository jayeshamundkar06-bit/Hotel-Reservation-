import java.time.LocalDate;

public class Room {
    private int roomNumber;
    private RoomType type;
    private boolean isAvailable;
    
    public Room(int roomNumber, RoomType type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isAvailable = true;
    }
    
    public int getRoomNumber() {
        return roomNumber;
    }
    
    public RoomType getType() {
        return type;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
    
    @Override
    public String toString() {
        return "Room " + roomNumber + " - " + type.getName() + " ($" + type.getPricePerNight() + "/night)";
    }
}
