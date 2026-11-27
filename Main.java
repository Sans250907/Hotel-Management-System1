
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

class Booking {
    int guestId, roomNo, days;
    String name, mobile, roomType;
    double bill;

    Booking(int guestId, String name, String mobile,
            int roomNo, String roomType, int days) {

        this.guestId = guestId;
        this.name = name;
        this.mobile = mobile;
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.days = days;

        if (roomType.equals("Single"))
            bill = days * 1000;
        else if (roomType.equals("Double"))
            bill = days * 1800;
        else
            bill = days * 2500;
    }
}

public class Main extends JFrame {

    JTextField idField, nameField, mobileField;
    JTextField roomField, daysField;

    JComboBox<String> roomType;

    JTable table;
    DefaultTableModel model;

    ArrayList<Booking> bookings = new ArrayList<>();

    Main() {

        setTitle("Hotel Booking Management System");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Heading
        JLabel title = new JLabel(
            "HOTEL BOOKING MANAGEMENT SYSTEM"
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setOpaque(true);
        title.setBackground(new Color(25, 55, 90));
        title.setPreferredSize(new Dimension(900, 65));

        // Form
        JPanel form = new JPanel(new GridLayout(5, 2, 12, 12));
        form.setBorder(BorderFactory.createTitledBorder(
            "Guest Booking Details"
        ));

        idField = new JTextField();
        nameField = new JTextField();
        mobileField = new JTextField();
        roomField = new JTextField();
        daysField = new JTextField();

        roomType = new JComboBox<>(
            new String[]{"Single", "Double", "Deluxe"}
        );

        form.add(new JLabel("Guest ID:"));
        form.add(idField);

        form.add(new JLabel("Guest Name:"));
        form.add(nameField);

        form.add(new JLabel("Mobile Number:"));
        form.add(mobileField);

        form.add(new JLabel("Room Number:"));
        form.add(roomField);

        form.add(new JLabel("Room Type:"));
        form.add(roomType);

        // Days field
        JPanel daysPanel = new JPanel(new GridLayout(1, 2, 12, 12));
        daysPanel.add(new JLabel("Number of Days:"));
        daysPanel.add(daysField);

        // Buttons
        JButton bookButton = new JButton("Book Room");
        JButton viewButton = new JButton("View Bookings");
        JButton checkButton = new JButton("Check Availability");
        JButton cancelButton = new JButton("Cancel Booking");
        JButton clearButton = new JButton("Clear");

        JPanel buttons = new JPanel(new GridLayout(1, 5, 8, 8));

        buttons.add(bookButton);
        buttons.add(viewButton);
        buttons.add(checkButton);
        buttons.add(cancelButton);
        buttons.add(clearButton);

        bookButton.setBackground(new Color(35, 140, 85));
        bookButton.setForeground(Color.WHITE);

        cancelButton.setBackground(new Color(190, 55, 55));
        cancelButton.setForeground(Color.WHITE);

        // Table
        model = new DefaultTableModel(
            new String[]{
                "Guest ID", "Name", "Mobile",
                "Room No", "Room Type", "Days", "Bill"
            }, 0
        );

        table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(table);

        // Layout
        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        top.add(title, BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);

        JPanel lower = new JPanel(new BorderLayout(10, 10));
        lower.add(daysPanel, BorderLayout.NORTH);
        lower.add(buttons, BorderLayout.SOUTH);

        top.add(lower, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Button Actions
        bookButton.addActionListener(e -> bookRoom());
        viewButton.addActionListener(e -> viewBookings());
        checkButton.addActionListener(e -> checkAvailability());
        cancelButton.addActionListener(e -> cancelBooking());
        clearButton.addActionListener(e -> clearFields());

        setVisible(true);
    }

    // Book Room
    void bookRoom() {

        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            String mobile = mobileField.getText().trim();
            int room = Integer.parseInt(roomField.getText().trim());
            String type = roomType.getSelectedItem().toString();
            int days = Integer.parseInt(daysField.getText().trim());

            if (name.isEmpty() || mobile.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
                return;
            }

            if (!mobile.matches("[0-9]{10}")) {
                JOptionPane.showMessageDialog(this,
                    "Enter valid 10-digit mobile number!");
                return;
            }

            if (days <= 0 || id <= 0 || room <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Enter valid ID, room number and days!");
                return;
            }

            for (Booking b : bookings) {
                if (b.guestId == id) {
                    JOptionPane.showMessageDialog(this,
                        "Guest ID already exists!");
                    return;
                }

                if (b.roomNo == room) {
                    JOptionPane.showMessageDialog(this,
                        "Room is already booked!");
                    return;
                }
            }

            Booking b = new Booking(
                id, name, mobile, room, type, days
            );

            bookings.add(b);

            JOptionPane.showMessageDialog(this,
                "Room Booked Successfully!\nTotal Bill: Rs. " + b.bill
            );

            clearFields();
            viewBookings();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter valid numeric details!");
        }
    }

    // View Bookings
    void viewBookings() {

        model.setRowCount(0);

        for (Booking b : bookings) {
            model.addRow(new Object[]{
                b.guestId,
                b.name,
                b.mobile,
                b.roomNo,
                b.roomType,
                b.days,
                "Rs. " + b.bill
            });
        }
    }

    // Check Availability
    void checkAvailability() {

        try {
            int room = Integer.parseInt(roomField.getText().trim());

            for (Booking b : bookings) {
                if (b.roomNo == room) {
                    JOptionPane.showMessageDialog(this,
                        "Room is NOT Available!");
                    return;
                }
            }

            JOptionPane.showMessageDialog(this,
                "Room is Available!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Enter a valid room number!");
        }
    }

    // Cancel Booking
    void cancelBooking() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                "Select a booking from the table!");
            return;
        }

        int id = Integer.parseInt(
            model.getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Do you want to cancel this booking?",
            "Confirm",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            bookings.removeIf(b -> b.guestId == id);

            viewBookings();

            JOptionPane.showMessageDialog(this,
                "Booking Cancelled Successfully!");
        }
    }

    // Clear Fields
    void clearFields() {
        idField.setText("");
        nameField.setText("");
        mobileField.setText("");
        roomField.setText("");
        daysField.setText("");
        roomType.setSelectedIndex(0);
        table.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main();
        });
    }
}
