import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.regex.*;

public class CarRentalGUI extends JFrame {
    private JTextField aadharField, panField, licenseField;
    private JComboBox<String> carDropdown;
    private JTextArea outputArea;
    private JButton rentButton;

    private String[] cars = {"Toyota Crysta - Rs. 15000/day", "Honda Amaze - Rs. 10000/day", 
                             "Ford Endeavour - Rs. 25000/day", "Mahindra Thar - Rs. 20000/day", 
                             "Maruti Suzuki Dzire - Rs. 10000/day"};

    public CarRentalGUI() {
        setTitle("Car Rental Management System");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null); // Disable layout manager to use setBounds()

        // Aadhar Label & Field
        JLabel aadharLabel = new JLabel("Aadhar Number:");
        aadharLabel.setBounds(50, 30, 150, 30);
        add(aadharLabel);

        aadharField = new JTextField();
        aadharField.setBounds(200, 30, 200, 30);
        add(aadharField);

        // PAN Label & Field
        JLabel panLabel = new JLabel("PAN Number:");
        panLabel.setBounds(50, 80, 150, 30);
        add(panLabel);

        panField = new JTextField();
        panField.setBounds(200, 80, 200, 30);
        add(panField);

        // License Label & Field
        JLabel licenseLabel = new JLabel("Driving License Number:");
        licenseLabel.setBounds(50, 130, 150, 30);
        add(licenseLabel);

        licenseField = new JTextField();
        licenseField.setBounds(200, 130, 200, 30);
        add(licenseField);

        // Car Selection Label & Dropdown
        JLabel carLabel = new JLabel("Select Car:");
        carLabel.setBounds(50, 180, 150, 30);
        add(carLabel);

        carDropdown = new JComboBox<>(cars);
        carDropdown.setBounds(200, 180, 200, 30);
        add(carDropdown);

        // Rent Button
        rentButton = new JButton("Rent Car");
        rentButton.setBounds(150, 230, 150, 40);
        add(rentButton);

        // Output Area
        outputArea = new JTextArea();
        outputArea.setBounds(50, 290, 350, 100);
        outputArea.setEditable(false);
        add(outputArea);

        // Button Click Event
        rentButton.addActionListener(e -> rentCar());
    }

    private void rentCar() {
        String aadhar = aadharField.getText();
        String pan = panField.getText();
        String license = licenseField.getText();
        String selectedCar = (String) carDropdown.getSelectedItem();

        // Validation
        if (!Pattern.matches("^[2-9]\\d{3}\\s\\d{4}\\s\\d{4}$", aadhar)) {
            outputArea.setText("Invalid Aadhar number format.");
            return;
        }
        if (!Pattern.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}", pan)) {
            outputArea.setText("Invalid PAN number format.");
            return;
        }
        if (!Pattern.matches("[A-Z]{2}\\d{13}", license)) {
            outputArea.setText("Invalid Driving License number format.");
            return;
        }

        outputArea.setText("Car Rented Successfully!\nCar: " + selectedCar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CarRentalGUI().setVisible(true);
        });
    }
}
