package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    JButton submit, reset, close;
    JTextField tfusername;
    JPasswordField tfpassword;

    public Login() {
        setTitle("Airline Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);

        // Main panel with gradient background
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 102, 204), 0, getHeight(), new Color(0, 51, 102));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(null);

        JLabel title = new JLabel("Login to Airline System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(120, 20, 250, 30);
        panel.add(title);

        JLabel lblusername = new JLabel("Username:");
        lblusername.setForeground(Color.WHITE);
        lblusername.setBounds(50, 80, 100, 25);
        panel.add(lblusername);

        tfusername = new JTextField();
        tfusername.setBounds(150, 80, 200, 25);
        tfusername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(tfusername);

        JLabel lblpassword = new JLabel("Password:");
        lblpassword.setForeground(Color.WHITE);
        lblpassword.setBounds(50, 120, 100, 25);
        panel.add(lblpassword);

        tfpassword = new JPasswordField();
        tfpassword.setBounds(150, 120, 200, 25);
        tfpassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(tfpassword);

        submit = createStyledButton("Submit", new Color(0, 204, 102));
        submit.setBounds(50, 180, 100, 30);
        panel.add(submit);

        reset = createStyledButton("Reset", new Color(255, 153, 0));
        reset.setBounds(170, 180, 100, 30);
        panel.add(reset);

        close = createStyledButton("Close", new Color(204, 0, 0));
        close.setBounds(290, 180, 100, 30);
        panel.add(close);

        submit.addActionListener(this);
        reset.addActionListener(this);
        close.addActionListener(this);

        add(panel);
        setVisible(true);
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        return button;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String username = tfusername.getText();
            String password = new String(tfpassword.getPassword());

            try {
                Conn c = new Conn();
                String query = "select * from login where username = '" + username + "' and password = '" + password + "'";
                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {
                    new Home();
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == reset) {
            tfusername.setText("");
            tfpassword.setText("");
        } else if (ae.getSource() == close) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
