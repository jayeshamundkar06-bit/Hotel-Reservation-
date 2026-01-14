public enum RoomType {
    STANDARD("Standard", 100.0),
    DELUXE("Deluxe", 150.0),
    SUITE("Suite", 250.0);
    
    private final String name;
    private final double pricePerNight;
    
    RoomType(String name, double pricePerNight) {
        this.name = name;
        this.pricePerNight = pricePerNight;
    }
    
    public String getName() {
        return name;
    }
    
    public double getPricePerNight() {
        return pricePerNight;
    }
}
