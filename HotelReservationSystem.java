import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class HotelReservationSystem extends JFrame {
    private Hotel hotel;
    private JComboBox<RoomType> roomTypeCombo;
    private JTextField checkInField;
    private JTextField checkOutField;
    private JTextArea resultArea;
    private JTextField guestNameField;
    private JTextField guestEmailField;
    private JTextField roomNumberField;
    private JTextField reservationIdField;
    private JTextField paymentResIdField;
    private JTextArea bookingDetailsArea; // For My Reservations tab
    private JTextArea detailsArea; // For Booking Details tab
    
    public HotelReservationSystem() {
        hotel = new Hotel();
        initializeGUI();
    }
    
    private void initializeGUI() {
        setTitle("Hotel Reservation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        // Main panel with styling
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(245, 245, 250));
        
        // Header
        JLabel headerLabel = new JLabel("<html><h1 style='color: #2c3e50; text-align: center;'>Hotel Reservation System</h1></html>", SwingConstants.CENTER);
        headerLabel.setBorder(new EmptyBorder(10, 0, 20, 0));
        mainPanel.add(headerLabel, BorderLayout.NORTH);
        
        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Search & Book Tab
        tabbedPane.addTab("Search & Book", createSearchBookPanel());
        
        // My Reservations Tab
        tabbedPane.addTab("My Reservations", createReservationsPanel());
        
        // Booking Details Tab
        tabbedPane.addTab("Booking Details", createBookingDetailsPanel());
        
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createSearchBookPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);
        
        // Search section
        JPanel searchPanel = createStyledPanel("Search Available Rooms");
        searchPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        searchPanel.add(new JLabel("Room Type:"), gbc);
        gbc.gridx = 1;
        roomTypeCombo = new JComboBox<>(RoomType.values());
        roomTypeCombo.insertItemAt(null, 0);
        roomTypeCombo.setSelectedIndex(0);
        roomTypeCombo.setPreferredSize(new Dimension(200, 30));
        searchPanel.add(roomTypeCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        searchPanel.add(new JLabel("Check-in Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        checkInField = new JTextField(15);
        checkInField.setPreferredSize(new Dimension(200, 30));
        searchPanel.add(checkInField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        searchPanel.add(new JLabel("Check-out Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        checkOutField = new JTextField(15);
        checkOutField.setPreferredSize(new Dimension(200, 30));
        searchPanel.add(checkOutField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JButton searchButton = createStyledButton("Search Rooms", new Color(52, 152, 219));
        searchButton.addActionListener(e -> searchRooms());
        searchPanel.add(searchButton, gbc);
        
        // Results area
        resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        resultArea.setBorder(BorderFactory.createTitledBorder("Available Rooms"));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        
        // Booking section
        JPanel bookingPanel = createStyledPanel("Make Reservation");
        bookingPanel.setLayout(new GridBagLayout());
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        bookingPanel.add(new JLabel("Guest Name:"), gbc);
        gbc.gridx = 1;
        guestNameField = new JTextField(15);
        guestNameField.setPreferredSize(new Dimension(200, 30));
        bookingPanel.add(guestNameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        bookingPanel.add(new JLabel("Guest Email:"), gbc);
        gbc.gridx = 1;
        guestEmailField = new JTextField(15);
        guestEmailField.setPreferredSize(new Dimension(200, 30));
        bookingPanel.add(guestEmailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        bookingPanel.add(new JLabel("Room Number:"), gbc);
        gbc.gridx = 1;
        roomNumberField = new JTextField(15);
        roomNumberField.setPreferredSize(new Dimension(200, 30));
        bookingPanel.add(roomNumberField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JButton bookButton = createStyledButton("Book Room", new Color(46, 204, 113));
        bookButton.addActionListener(e -> bookRoom());
        bookingPanel.add(bookButton, gbc);
        
        // Layout
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.add(searchPanel, BorderLayout.NORTH);
        leftPanel.add(scrollPane, BorderLayout.CENTER);
        
        panel.add(leftPanel, BorderLayout.CENTER);
        panel.add(bookingPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createReservationsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);
        
        // View reservations section
        JPanel viewPanel = createStyledPanel("View All Reservations");
        viewPanel.setLayout(new GridBagLayout());
        GridBagConstraints viewGbc = new GridBagConstraints();
        viewGbc.insets = new Insets(5, 5, 5, 5);
        viewGbc.fill = GridBagConstraints.HORIZONTAL;
        JButton viewButton = createStyledButton("Load Reservations", new Color(52, 152, 219));
        viewButton.addActionListener(e -> viewReservations());
        viewPanel.add(viewButton, viewGbc);
        
        // Cancel reservation section
        JPanel cancelPanel = createStyledPanel("Cancel Reservation");
        cancelPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        cancelPanel.add(new JLabel("Reservation ID:"), gbc);
        gbc.gridx = 1;
        reservationIdField = new JTextField(15);
        reservationIdField.setPreferredSize(new Dimension(200, 30));
        cancelPanel.add(reservationIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JButton cancelButton = createStyledButton("Cancel Reservation", new Color(231, 76, 60));
        cancelButton.addActionListener(e -> cancelReservation());
        cancelPanel.add(cancelButton, gbc);
        
        // Payment section
        JPanel paymentPanel = createStyledPanel("Process Payment");
        paymentPanel.setLayout(new GridBagLayout());
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        paymentPanel.add(new JLabel("Reservation ID:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        paymentResIdField = new JTextField(15);
        paymentResIdField.setPreferredSize(new Dimension(200, 30));
        paymentResIdField.setEditable(true);
        paymentResIdField.setEnabled(true);
        paymentResIdField.setFocusable(true);
        paymentPanel.add(paymentResIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        paymentPanel.add(new JLabel("Payment Method:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JComboBox<String> paymentMethodCombo = new JComboBox<>(new String[]{"Credit Card", "Debit Card", "PayPal", "Cash"});
        paymentMethodCombo.setPreferredSize(new Dimension(200, 30));
        paymentPanel.add(paymentMethodCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JButton payButton = createStyledButton("Process Payment", new Color(155, 89, 182));
        payButton.addActionListener(e -> processPayment(paymentResIdField.getText(), 
                                                       (String)paymentMethodCombo.getSelectedItem()));
        paymentPanel.add(payButton, gbc);
        
        // Results area for My Reservations tab
        bookingDetailsArea = new JTextArea(15, 50);
        bookingDetailsArea.setEditable(false);
        bookingDetailsArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        bookingDetailsArea.setBorder(BorderFactory.createTitledBorder("Reservations & Details"));
        JScrollPane scrollPane = new JScrollPane(bookingDetailsArea);
        
        // Layout
        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        topPanel.add(viewPanel);
        topPanel.add(cancelPanel);
        topPanel.add(paymentPanel);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createBookingDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.WHITE);
        
        JPanel searchPanel = createStyledPanel("View Booking Details");
        searchPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        searchPanel.add(new JLabel("Reservation ID:"), gbc);
        gbc.gridx = 1;
        JTextField detailResIdField = new JTextField(15);
        detailResIdField.setPreferredSize(new Dimension(200, 30));
        searchPanel.add(detailResIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JButton viewButton = createStyledButton("View Details", new Color(52, 152, 219));
        viewButton.addActionListener(e -> viewBookingDetails(detailResIdField.getText()));
        searchPanel.add(viewButton, gbc);
        
        detailsArea = new JTextArea(20, 60);
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        detailsArea.setBorder(BorderFactory.createTitledBorder("Booking Details"));
        JScrollPane scrollPane = new JScrollPane(detailsArea);
        
        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createStyledPanel(String title) {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            title, 0, 0, new Font("Segoe UI", Font.BOLD, 13), new Color(52, 73, 94)));
        panel.setBackground(new Color(250, 250, 250));
        return panel;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(150, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private void searchRooms() {
        try {
            String checkInStr = checkInField.getText().trim();
            String checkOutStr = checkOutField.getText().trim();
            
            if (checkInStr.isEmpty() || checkOutStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both check-in and check-out dates.", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            LocalDate checkIn = LocalDate.parse(checkInStr);
            LocalDate checkOut = LocalDate.parse(checkOutStr);
            
            if (checkOut.isBefore(checkIn) || checkOut.isEqual(checkIn)) {
                JOptionPane.showMessageDialog(this, "Check-out date must be after check-in date.", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (checkIn.isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(this, "Check-in date cannot be in the past.", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            RoomType selectedType = (RoomType) roomTypeCombo.getSelectedItem();
            List<Room> availableRooms = hotel.searchAvailableRooms(selectedType, checkIn, checkOut);
            
            if (availableRooms.isEmpty()) {
                resultArea.setText("No available rooms found for the selected criteria.");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(String.format("Found %d available room(s):\n\n", availableRooms.size()));
                for (Room room : availableRooms) {
                    long nights = java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
                    double totalPrice = nights * room.getType().getPricePerNight();
                    sb.append(String.format("%s\n", room));
                    sb.append(String.format("  Total for %d night(s): $%.2f\n\n", nights, totalPrice));
                }
                resultArea.setText(sb.toString());
            }
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Please use YYYY-MM-DD format.", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void bookRoom() {
        try {
            String guestName = guestNameField.getText().trim();
            String guestEmail = guestEmailField.getText().trim();
            String roomNumberStr = roomNumberField.getText().trim();
            String checkInStr = checkInField.getText().trim();
            String checkOutStr = checkOutField.getText().trim();
            
            if (guestName.isEmpty() || guestEmail.isEmpty() || roomNumberStr.isEmpty() ||
                checkInStr.isEmpty() || checkOutStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int roomNumber = Integer.parseInt(roomNumberStr);
            LocalDate checkIn = LocalDate.parse(checkInStr);
            LocalDate checkOut = LocalDate.parse(checkOutStr);
            
            Room room = hotel.findRoomByNumber(roomNumber);
            if (room == null) {
                JOptionPane.showMessageDialog(this, "Room not found.", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Reservation reservation = hotel.makeReservation(guestName, guestEmail, roomNumber,
                                                          room.getType(), checkIn, checkOut);
            
            if (reservation == null) {
                JOptionPane.showMessageDialog(this, "Room is not available for the selected dates.", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                String message = String.format(
                    "Reservation successful!\n\nReservation ID: %d\nGuest: %s\nRoom: %d (%s)\n" +
                    "Check-in: %s\nCheck-out: %s\nTotal Amount: $%.2f\n\nPlease proceed to payment.",
                    reservation.getReservationId(), reservation.getGuestName(),
                    reservation.getRoomNumber(), reservation.getRoomType().getName(),
                    reservation.getCheckIn(), reservation.getCheckOut(), reservation.getTotalAmount());
                JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Clear fields
                guestNameField.setText("");
                guestEmailField.setText("");
                roomNumberField.setText("");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid room number.", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Please use YYYY-MM-DD format.", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void viewReservations() {
        List<Reservation> reservations = hotel.getAllReservations();
        
        if (reservations.isEmpty()) {
            bookingDetailsArea.setText("No reservations found.");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("Total Reservations: %d\n\n", reservations.size()));
            for (Reservation res : reservations) {
                sb.append(res.toString());
                sb.append("\n\n");
            }
            bookingDetailsArea.setText(sb.toString());
        }
    }
    
    private void cancelReservation() {
        try {
            String resIdStr = reservationIdField.getText().trim();
            if (resIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a reservation ID.", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int reservationId = Integer.parseInt(resIdStr);
            boolean cancelled = hotel.cancelReservation(reservationId);
            
            if (cancelled) {
                JOptionPane.showMessageDialog(this, 
                    String.format("Reservation %d has been cancelled successfully.", reservationId),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                reservationIdField.setText("");
                viewReservations(); // Refresh the view
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Reservation not found or already cancelled.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid reservation ID.", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void processPayment(String resIdStr, String paymentMethod) {
        try {
            if (resIdStr == null || resIdStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a reservation ID.", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int reservationId = Integer.parseInt(resIdStr.trim());
            Payment payment = hotel.processPayment(reservationId, paymentMethod);
            
            if (payment != null && payment.isSuccessful()) {
                JOptionPane.showMessageDialog(this, 
                    String.format("Payment processed successfully!\n\n%s", payment.toString()),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                paymentResIdField.setText(""); // Clear the field
                viewReservations(); // Refresh the view
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Payment failed. Reservation not found, already paid, or cancelled.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid reservation ID.", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void viewBookingDetails(String resIdStr) {
        try {
            if (resIdStr == null || resIdStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a reservation ID.", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int reservationId = Integer.parseInt(resIdStr.trim());
            Reservation res = hotel.findReservationById(reservationId);
            
            if (res == null) {
                detailsArea.setText("Reservation not found.");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("=======================================================\n");
                sb.append("           BOOKING DETAILS\n");
                sb.append("=======================================================\n\n");
                sb.append(String.format("Reservation ID:     %d\n", res.getReservationId()));
                sb.append(String.format("Guest Name:         %s\n", res.getGuestName()));
                sb.append(String.format("Guest Email:        %s\n", res.getGuestEmail()));
                sb.append(String.format("Room Number:        %d\n", res.getRoomNumber()));
                sb.append(String.format("Room Type:          %s\n", res.getRoomType().getName()));
                sb.append(String.format("Check-in Date:      %s\n", res.getCheckIn()));
                sb.append(String.format("Check-out Date:     %s\n", res.getCheckOut()));
                sb.append(String.format("Number of Nights:   %d\n", res.getNumberOfNights()));
                sb.append(String.format("Price per Night:    $%.2f\n", res.getRoomType().getPricePerNight()));
                sb.append(String.format("Total Amount:       $%.2f\n", res.getTotalAmount()));
                sb.append(String.format("Payment Status:     %s\n", res.isPaid() ? "Paid" : "Pending"));
                sb.append(String.format("Reservation Status: %s\n", res.isCancelled() ? "Cancelled" : "Active"));
                sb.append("\n=======================================================\n");
                detailsArea.setText(sb.toString());
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid reservation ID.", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            HotelReservationSystem app = new HotelReservationSystem();
            app.setVisible(true);
        });
    }
}
