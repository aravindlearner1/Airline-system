package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;

public class BookFlight extends JFrame implements ActionListener {

    JTextField tfaadhar;
    JLabel tfname, tfnationality, tfaddress, labelgender, labelfname, labelfcode;
    JButton bookflight, fetchButton, flight;
    Choice source, destination;
    JDateChooser dcdate;

    public BookFlight() {
        setTitle("Air India - Book Flight");
        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(null);

        // ====== HEADER WITH LOGO ======
        ImageIcon logoIcon = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/airindia.png"));
        Image scaledLogo = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
        logoLabel.setBounds(40, 10, 80, 80);
        add(logoLabel);

        JLabel heading = new JLabel("Book Your Flight");
        heading.setBounds(140, 30, 500, 40);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(new Color(178, 34, 34));
        add(heading);

        // ====== FORM PANEL ======
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2));
        formPanel.setBounds(40, 100, 500, 500);
        add(formPanel);

        int y = 20;
        int gap = 50;

        // Aadhar
        formPanel.add(makeLabel("Aadhar:", 20, y));
        tfaadhar = makeTextField(160, y);
        formPanel.add(tfaadhar);

        fetchButton = makeButton("Fetch User", 350, y, 120, 30);
        formPanel.add(fetchButton);

        y += gap;
        formPanel.add(makeLabel("Name:", 20, y));
        tfname = makeValueLabel(160, y);
        formPanel.add(tfname);

        y += gap;
        formPanel.add(makeLabel("Nationality:", 20, y));
        tfnationality = makeValueLabel(160, y);
        formPanel.add(tfnationality);

        y += gap;
        formPanel.add(makeLabel("Address:", 20, y));
        tfaddress = makeValueLabel(160, y);
        formPanel.add(tfaddress);

        y += gap;
        formPanel.add(makeLabel("Gender:", 20, y));
        labelgender = makeValueLabel(160, y);
        formPanel.add(labelgender);

        y += gap;
        formPanel.add(makeLabel("Source:", 20, y));
        source = new Choice();
        source.setBounds(160, y, 150, 25);
        formPanel.add(source);

        y += gap;
        formPanel.add(makeLabel("Destination:", 20, y));
        destination = new Choice();
        destination.setBounds(160, y, 150, 25);
        formPanel.add(destination);

        flight = makeButton("Fetch Flights", 330, y, 130, 25);
        formPanel.add(flight);

        y += gap;
        formPanel.add(makeLabel("Flight Name:", 20, y));
        labelfname = makeValueLabel(160, y);
        formPanel.add(labelfname);

        y += gap;
        formPanel.add(makeLabel("Flight Code:", 20, y));
        labelfcode = makeValueLabel(160, y);
        formPanel.add(labelfcode);

        y += gap;
        formPanel.add(makeLabel("Date of Travel:", 20, y));
        dcdate = new JDateChooser();
        dcdate.setBounds(160, y, 150, 25);
        formPanel.add(dcdate);

        // Load flight data
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM flight");
            while (rs.next()) {
                source.add(rs.getString("source"));
                destination.add(rs.getString("destination"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ====== IMAGE PANEL ======
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/details.jpg"));
        Image i2 = i1.getImage().getScaledInstance(450, 320, Image.SCALE_SMOOTH);
        JLabel lblimage = new JLabel(new ImageIcon(i2));
        lblimage.setBounds(580, 120, 450, 320);
        add(lblimage);

        // ====== BOOK BUTTON ======
        bookflight = makeButton("Book Flight", 200, 620, 150, 35);
        add(bookflight);

        // Button actions
        fetchButton.addActionListener(this);
        flight.addActionListener(this);
        bookflight.addActionListener(this);

        setSize(1100, 700);
        setLocation(200, 50);
        setVisible(true);
    }

    // ===== Helper UI methods =====
    private JLabel makeLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 130, 25);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setForeground(new Color(70, 70, 70));
        return lbl;
    }

    private JTextField makeTextField(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 150, 25);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return tf;
    }

    private JLabel makeValueLabel(int x, int y) {
        JLabel lbl = new JLabel();
        lbl.setBounds(x, y, 250, 25);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lbl.setForeground(new Color(0, 51, 102));
        return lbl;
    }

    private JButton makeButton(String text, int x, int y, int w, int h) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, w, h);
        btn.setBackground(new Color(178, 34, 34));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        return btn;
    }

    // ===== Action Handler =====
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == fetchButton) {
            String aadhar = tfaadhar.getText();
            try {
                Conn conn = new Conn();
                ResultSet rs = conn.s.executeQuery("SELECT * FROM passenger WHERE aadhar = '" + aadhar + "'");
                if (rs.next()) {
                    tfname.setText(rs.getString("name"));
                    tfnationality.setText(rs.getString("nationality"));
                    tfaddress.setText(rs.getString("address"));
                    labelgender.setText(rs.getString("gender"));
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter correct Aadhar");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == flight) {
            String src = source.getSelectedItem();
            String dest = destination.getSelectedItem();
            try {
                Conn conn = new Conn();
                ResultSet rs = conn.s.executeQuery("SELECT * FROM flight WHERE source = '" + src + "' AND destination = '" + dest + "'");
                if (rs.next()) {
                    labelfname.setText(rs.getString("f_name"));
                    labelfcode.setText(rs.getString("f_code"));
                } else {
                    JOptionPane.showMessageDialog(null, "No Flights Found");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == bookflight) {
            Random random = new Random();
            String aadhar = tfaadhar.getText();
            String name = tfname.getText();
            String nationality = tfnationality.getText();
            String flightname = labelfname.getText();
            String flightcode = labelfcode.getText();
            String src = source.getSelectedItem();
            String des = destination.getSelectedItem();
            String ddate = ((JTextField) dcdate.getDateEditor().getUiComponent()).getText();

            try {
                Conn conn = new Conn();
                String query = "INSERT INTO reservation VALUES('PNR-" + random.nextInt(1000000) + "', 'TIC-" + random.nextInt(10000) + "', '" + aadhar + "', '" + name + "', '" + nationality + "', '" + flightname + "', '" + flightcode + "', '" + src + "', '" + des + "', '" + ddate + "')";
                conn.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Ticket Booked Successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new BookFlight();
    }
}
