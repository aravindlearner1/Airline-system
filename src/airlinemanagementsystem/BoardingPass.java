package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BoardingPass extends JFrame implements ActionListener {

    JTextField tfpnr;
    JLabel tfname, tfnationality, lblsrc, lbldest, labelfname, labelfcode, labeldate;
    JButton fetchButton;

    public BoardingPass() {
        setTitle("Air India - Boarding Pass");
        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(null);

        // ======= LOGO + HEADING =======
        ImageIcon logoIcon = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/airindia.png"));
        Image scaledLogo = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
        logoLabel.setBounds(20, 10, 80, 80);
        add(logoLabel);

        JLabel heading = new JLabel("AIR INDIA");
        heading.setBounds(120, 20, 400, 40);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 34));
        heading.setForeground(new Color(178, 34, 34));
        add(heading);

        JLabel subheading = new JLabel("Boarding Pass");
        subheading.setBounds(120, 60, 400, 25);
        subheading.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        subheading.setForeground(new Color(25, 25, 112));
        add(subheading);

        // ======= MAIN CARD PANEL =======
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(null);
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBounds(60, 110, 870, 280);
        cardPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2));
        add(cardPanel);

        // ======= PNR INPUT =======
        JLabel lblaadhar = new JLabel("PNR:");
        lblaadhar.setBounds(30, 20, 80, 25);
        lblaadhar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        cardPanel.add(lblaadhar);

        tfpnr = new JTextField();
        tfpnr.setBounds(100, 20, 180, 25);
        tfpnr.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cardPanel.add(tfpnr);

        fetchButton = new JButton("Fetch Details");
        fetchButton.setBackground(new Color(178, 34, 34));
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        fetchButton.setBounds(300, 20, 150, 25);
        fetchButton.addActionListener(this);
        cardPanel.add(fetchButton);

        // ======= PASSENGER DETAILS =======
        int y = 70;
        int gap = 40;

        cardPanel.add(makeLabel("Name:", 30, y));
        tfname = makeValueLabel(150, y);
        cardPanel.add(tfname);

        cardPanel.add(makeLabel("Nationality:", 450, y));
        tfnationality = makeValueLabel(600, y);
        cardPanel.add(tfnationality);

        y += gap;
        cardPanel.add(makeLabel("Source:", 30, y));
        lblsrc = makeValueLabel(150, y);
        cardPanel.add(lblsrc);

        cardPanel.add(makeLabel("Destination:", 450, y));
        lbldest = makeValueLabel(600, y);
        cardPanel.add(lbldest);

        y += gap;
        cardPanel.add(makeLabel("Flight Name:", 30, y));
        labelfname = makeValueLabel(150, y);
        cardPanel.add(labelfname);

        cardPanel.add(makeLabel("Flight Code:", 450, y));
        labelfcode = makeValueLabel(600, y);
        cardPanel.add(labelfcode);

        y += gap;
        cardPanel.add(makeLabel("Date:", 30, y));
        labeldate = makeValueLabel(150, y);
        cardPanel.add(labeldate);

        setSize(1000, 450);
        setLocation(300, 150);
        setVisible(true);
    }

    private JLabel makeLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 150, 25);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setForeground(new Color(70, 70, 70));
        return lbl;
    }

    private JLabel makeValueLabel(int x, int y) {
        JLabel lbl = new JLabel();
        lbl.setBounds(x, y, 250, 25);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lbl.setForeground(new Color(0, 51, 102));
        return lbl;
    }

    public void actionPerformed(ActionEvent ae) {
        String pnr = tfpnr.getText();

        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM reservation WHERE PNR = '" + pnr + "'";
            ResultSet rs = conn.s.executeQuery(query);

            if (rs.next()) {
                tfname.setText(rs.getString("name"));
                tfnationality.setText(rs.getString("nationality"));
                lblsrc.setText(rs.getString("src"));
                lbldest.setText(rs.getString("des"));
                labelfname.setText(rs.getString("flightname"));
                labelfcode.setText(rs.getString("flightcode"));
                labeldate.setText(rs.getString("ddate"));
            } else {
                JOptionPane.showMessageDialog(null, "Please enter a valid PNR");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new BoardingPass();
    }
}
