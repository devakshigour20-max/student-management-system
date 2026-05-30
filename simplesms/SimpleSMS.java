package simplesms;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SimpleSMS {

    JFrame f;
    JTextField t1, t2;
    JButton add, view, clear;

    public SimpleSMS() {

        f = new JFrame("Student Management System");

        JLabel l1 = new JLabel("Name:");
        JLabel l2 = new JLabel("Course:");

        l1.setBounds(30,50,100,30);
        l2.setBounds(30,100,100,30);

        t1 = new JTextField();
        t2 = new JTextField();

        t1.setBounds(120,50,150,30);
        t2.setBounds(120,100,150,30);

        add = new JButton("Add");
        view = new JButton("View");
        clear = new JButton("Clear");

        add.setBounds(30,170,80,30);
        view.setBounds(130,170,80,30);
        clear.setBounds(230,170,80,30);

        // UI Improve
        Font font = new Font("Arial", Font.BOLD, 14);
        l1.setFont(font);
        l2.setFont(font);
        t1.setFont(font);
        t2.setFont(font);

        f.getContentPane().setBackground(Color.LIGHT_GRAY);

        f.add(l1); f.add(l2);
        f.add(t1); f.add(t2);
        f.add(add); f.add(view); f.add(clear);

        // 🔥 ADD BUTTON
        add.addActionListener(e -> {
            try {
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sms",
                    "root",
                    "root"
                );

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO students(name,course) VALUES(?,?)"
                );

                ps.setString(1, t1.getText());
                ps.setString(2, t2.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(f, "Added Successfully!");

                con.close();
            } catch(Exception ex){
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });

        // 🔥 VIEW BUTTON (TABLE)
        view.addActionListener(e -> {
            try {
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sms",
                    "root",
                    "root"
                );

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM students");

                String[] columnNames = {"ID", "Name", "Course"};
                javax.swing.table.DefaultTableModel model =
                        new javax.swing.table.DefaultTableModel(columnNames, 0);

                while(rs.next()){
                    model.addRow(new Object[]{
                            rs.getInt(1),
                            rs.getString(2),
                            rs.getString(3)
                    });
                }

                JTable table = new JTable(model);
                JScrollPane sp = new JScrollPane(table);

                JFrame tableFrame = new JFrame("Student Data");
                tableFrame.add(sp);
                tableFrame.setSize(400,300);
                tableFrame.setVisible(true);

                con.close();

            } catch(Exception ex){
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });

        // 🔥 CLEAR BUTTON
        clear.addActionListener(e -> {
            t1.setText("");
            t2.setText("");
        });

        f.setSize(350,300);
        f.setLayout(null);
        f.setVisible(true);
        
    }

    public static void main(String[] args) {
        new SimpleSMS();
    }
}
