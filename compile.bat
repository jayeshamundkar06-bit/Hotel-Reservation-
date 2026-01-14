@echo off
echo Compiling Hotel Reservation System...
javac -encoding UTF-8 RoomType.java Room.java Reservation.java Payment.java FileManager.java Hotel.java HotelReservationSystem.java
if %errorlevel% == 0 (
    echo Compilation successful!
    echo Run the application with: java HotelReservationSystem
) else (
    echo Compilation failed!
    pause
)
