package studentmanagement;

import javax.swing.*;
import java.awt.*;

public class StudentForm 
{
	public static void main(String[] args) 
	{
		JFrame frame = new JFrame("STUDENT MANAGEMENT SYSTEM");

        frame.setSize(1000,1200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        
        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM");
        title.setBounds(120, 20, 400, 40);
        title.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
        title.setForeground(new java.awt.Color(101, 65, 165));
        frame.add(title);
        
        JLabel subtitle = new JLabel("Manage Student Records Easily");
        subtitle.setBounds(170, 60, 350, 25);
        subtitle.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 15));
        subtitle.setForeground(new java.awt.Color(92,45,145));
        frame.add(subtitle);
        
        JLabel detailsLabel = new JLabel("STUDENT DETAILS");
        detailsLabel.setBounds(60,100, 230, 30);
        detailsLabel.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
        detailsLabel.setForeground(new java.awt.Color(110,85, 165));
        frame.add(detailsLabel);
        
        frame.getContentPane().setBackground(new java.awt.Color(245,220, 255));
        
        String[] columns = {"ID", "Name", "Age", "Department"};

        javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        table.setBackground(java.awt.Color.WHITE);
        table.setBackground(java.awt.Color.WHITE);
        table.setSelectionBackground(new java.awt.Color(230, 220, 250));
        table.setSelectionForeground(java.awt.Color.BLACK);
        table.setBackground(java.awt.Color.WHITE);
        
        
        table.getTableHeader().setBackground(new java.awt.Color(101, 65, 165));
        table.getTableHeader().setForeground(java.awt.Color.WHITE);
        table.getTableHeader().setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));

        table.setRowHeight(30);
        table.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 13));
        table.setGridColor(new java.awt.Color(220, 210, 240));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 550, 480, 150);

        frame.add(scrollPane);

        
        title.setBounds(120, 20, 400, 30);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        frame.add(title);

        JLabel idLabel = new JLabel("Student ID:");
        idLabel.setBounds(80,150,95, 30);
        frame.add(idLabel);
        idLabel.setFont(new Font("Arial", Font.BOLD, 14));
        idLabel.setForeground(new Color(101, 65, 165));

        JTextField idField = new JTextField();
        idField.setBounds(220,150, 220, 30);
        frame.add(idField);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(80,205, 120, 30);
        frame.add(nameLabel);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setForeground(new Color(101, 65, 165));
        
        JTextField nameField = new JTextField();
        nameField.setBounds(220,205,220, 30);
        frame.add(nameField);

        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(80,260, 120, 30);
        frame.add(ageLabel);
        ageLabel.setFont(new Font("Arial", Font.BOLD, 14));
        ageLabel.setForeground(new Color(101, 65, 165));


        JTextField ageField = new JTextField();
        ageField.setBounds(220,260, 220, 30);
        frame.add(ageField);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(80,315, 120, 30);
        frame.add(deptLabel);
        deptLabel.setFont(new Font("Arial", Font.BOLD, 14));
        deptLabel.setForeground(new Color(101, 65, 165));

        JTextField deptField = new JTextField();
        deptField.setBounds(220,315, 220, 30);
        frame.add(deptField);

        JButton addButton = new JButton("Add Student");
        addButton.setBackground(new java.awt.Color(101, 65, 165));
        addButton.setForeground(java.awt.Color.WHITE);
        
        addButton.setBounds(150, 380, 150, 35);
        frame.add(addButton);
        
        addButton.addActionListener(e -> {

            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String dept = deptField.getText();

                java.sql.Connection con = java.sql.DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_management",
                    "root",
                    "YOUR_PASSWORD"
                );

                String sql = "INSERT INTO students VALUES (?, ?, ?, ?)";

                java.sql.PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setInt(3, age);
                ps.setString(4, dept);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Student Added Successfully!");

                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });

        JButton clearButton = new JButton("Clear");
        
        
        clearButton.setBackground(new java.awt.Color(101, 65, 165));
        clearButton.setForeground(java.awt.Color.WHITE);
        clearButton.setBounds(400,380, 150, 35);
        frame.add(clearButton);
        
        JButton viewButton = new JButton("View All Students");
        
        viewButton.setBackground(new java.awt.Color(101, 65, 165));
        viewButton.setForeground(java.awt.Color.WHITE);
       
        viewButton.setBounds(150,430,150,35);
        frame.add(viewButton);
        
        JButton updateButton = new JButton("Update Student");
        
        updateButton.setBackground(new java.awt.Color(101, 65, 165));
        updateButton.setForeground(java.awt.Color.WHITE);
        
        updateButton.setBounds(400,480, 150, 35);
        frame.add(updateButton);
        
        JButton deleteButton = new JButton("Delete Student");
        
        deleteButton.setBackground(new java.awt.Color(101, 65, 165));
        deleteButton.setForeground(java.awt.Color.WHITE);
        
        deleteButton.setBounds(400, 430, 150, 35);
        frame.add(deleteButton);
        
        JButton searchButton = new JButton("Search Student");
        
        searchButton.setBackground(new java.awt.Color(101, 65, 165));
        searchButton.setForeground(java.awt.Color.WHITE);
        
        searchButton.setBounds(150,480, 180, 35);
        frame.add(searchButton);
        
        searchButton.addActionListener(e -> {

            try {
                int id = Integer.parseInt(idField.getText());

                java.sql.Connection con =
                    java.sql.DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/student_management",
                        "root",
                        "YOUR_PASSWORD"
                    );

                String sql = "SELECT * FROM students WHERE id=?";

                java.sql.PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, id);

                java.sql.ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    nameField.setText(rs.getString("name"));
                    ageField.setText(String.valueOf(rs.getInt("age")));
                    deptField.setText(rs.getString("department"));

                    JOptionPane.showMessageDialog(frame, "Student Found Successfully!");

                } else {
                    JOptionPane.showMessageDialog(frame, "Student Not Found!");
                }

                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });
        
        deleteButton.addActionListener(e -> {

            try {
                int id = Integer.parseInt(idField.getText());

                int confirm = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    java.sql.Connection con =
                        java.sql.DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/student_management",
                            "root",
                            "YOUR_PASSWORD"
                        );

                    String sql = "DELETE FROM students WHERE id=?";

                    java.sql.PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, id);

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(frame, "Student Deleted Successfully!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Student ID Not Found!");
                    }

                    con.close();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });
        
        updateButton.addActionListener(e -> {

            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String dept = deptField.getText();

                java.sql.Connection con =
                    java.sql.DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/student_management",
                        "root",
                        "YOUR_PASSWORD"
                    );

                String sql = "UPDATE students SET name=?, age=?, department=? WHERE id=?";

                java.sql.PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, dept.toUpperCase());
                ps.setInt(4, id);

                int result = ps.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(frame, "Student Updated Successfully!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Student ID Not Found!");
                }

                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });
        
        viewButton.addActionListener(e -> {

            try {
                model.setRowCount(0);

                java.sql.Connection con =
                    java.sql.DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/student_management",
                        "root",
                        "YOUR_PASSWORD"
                    );

                String sql = "SELECT * FROM students";

                java.sql.Statement st = con.createStatement();

                java.sql.ResultSet rs = st.executeQuery(sql);

                while (rs.next()) {

                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    int age = rs.getInt("age");
                    String dept = rs.getString("department");

                    model.addRow(new Object[]{id, name, age, dept});
                }

                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });

        clearButton.addActionListener(e -> {
            idField.setText("");
            nameField.setText("");
            ageField.setText("");
            deptField.setText("");
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
		

	}

}
